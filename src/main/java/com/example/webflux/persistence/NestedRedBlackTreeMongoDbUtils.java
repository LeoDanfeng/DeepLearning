package com.example.webflux.persistence;

import com.example.webflux.repos.ReactiveMongoDbTreeRepository;
import struct.map.MyNode;
import struct.map.RBTree;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * 嵌套结构红黑树MongoDB工具类
 * 专门用于以嵌套结构将红黑树保存到MongoDB和从MongoDB加载红黑树
 * 与原始的RedBlackTreeMongoDbUtils相比，本类使用嵌套结构存储完整树，而不是分散存储节点
 */
public class NestedRedBlackTreeMongoDbUtils<K extends Comparable<K>, V> {

    private final ReactiveMongoDbTreeRepository treeRepository;
    private final Class<K> keyClass;
    private final Class<V> valueClass;

    /**
     * 构造函数
     *
     * @param keyClass       键的类型
     * @param valueClass     值的类型
     * @param treeRepository 嵌套结构树的仓库
     */
    public NestedRedBlackTreeMongoDbUtils(
            Class<K> keyClass,
            Class<V> valueClass,
            ReactiveMongoDbTreeRepository treeRepository) {
        this.keyClass = keyClass;
        this.valueClass = valueClass;
        this.treeRepository = treeRepository;
    }

    /**
     * 将红黑树以嵌套结构保存到MongoDB
     *
     * @param tree     要保存的红黑树
     * @param treeName 树的名称
     * @return 保存后的树ID
     */
    public Mono<String> saveTreeAsNestedStructureToMongoDb(RBTree<K, V> tree, String treeName) {
        if (treeRepository == null) {
            return Mono.error(new IllegalStateException("TreeRepository is not initialized."));
        }

        // 转换根节点为嵌套结构
        MongoDbNestedNode rootNestedNode = convertToMongoDbNestedNode(tree.getRoot());

        // 创建完整的树文档
        MongoDbTree dbTree = new MongoDbTree(
                treeName,
                rootNestedNode,
                tree.size(),
                tree.getRoot().getKey().getClass().getName(),
                tree.getRoot().getValue().getClass().getName()
        );

        // 保存到MongoDB
        return treeRepository.save(dbTree)
                .map(MongoDbTree::getId);
    }

    /**
     * 从MongoDB加载嵌套结构的红黑树
     *
     * @param treeId 树的ID或名称
     * @return 加载的红黑树
     */
    @SuppressWarnings("unchecked")
    public Mono<RBTree<K, V>> loadTreeFromNestedStructure(String treeId) {
        if (treeRepository == null) {
            return Mono.error(new IllegalStateException("TreeRepository is not initialized."));
        }

        // 尝试先通过ID查找，如果找不到再尝试通过名称查找
        Mono<MongoDbTree> treeMono = treeRepository.findById(treeId)
                .switchIfEmpty(treeRepository.findByName(treeId));

        return treeMono.flatMap(dbTree -> {
            try {
                // 从嵌套结构构建树
                MyNode<K, V> rootNode = convertFromMongoDbNestedNode(
                        dbTree.getRootNode(), null);

                // 创建树实例
                RBTree<K, V> tree = new RBTree<>();
                // 使用反射设置根节点和大小
                setRoot(tree, rootNode);
                setSize(tree, dbTree.getSize());

                return Mono.just(tree);
            } catch (Exception e) {
                return Mono.error(new RuntimeException("Failed to load tree from nested structure", e));
            }
        });
    }

    /**
     * 将EzNode转换为MongoDbNestedNode（嵌套结构）
     */
    private MongoDbNestedNode convertToMongoDbNestedNode(MyNode<K, V> node) {
        if (node == null || node == MyNode.NIL) {
            return null;
        }

        MongoDbNestedNode nestedNode = new MongoDbNestedNode(
                node.getKey().toString(),
                node.getValue() != null ? node.getValue().toString() : null,
                node.isColor()
        );

        // 递归转换左子节点
        if (node.getLeft() != null && node.getLeft() != MyNode.NIL) {
            nestedNode.setLeftChild(convertToMongoDbNestedNode(node.getLeft()));
        }

        // 递归转换右子节点
        if (node.getRight() != null && node.getRight() != MyNode.NIL) {
            nestedNode.setRightChild(convertToMongoDbNestedNode(node.getRight()));
        }

        return nestedNode;
    }

    /**
     * 将MongoDbNestedNode转换为EzNode
     */
    private MyNode<K, V> convertFromMongoDbNestedNode(
            MongoDbNestedNode nestedNode,
            MyNode<K, V> parent) {
        if (nestedNode == null) {
            return null;
        }

        @SuppressWarnings("unchecked")
        MyNode<K, V> nil = (MyNode<K, V>) MyNode.NIL;

        // 转换键和值
        K key = convertValue(nestedNode.getKey(), keyClass);
        V value = nestedNode.getValue() != null ? convertValue(nestedNode.getValue(), valueClass) : null;

        // 创建节点
        MyNode<K, V> node = new MyNode<>(key, value);
        node.setColor(nestedNode.isColor());
        node.setParent(parent != null ? parent : nil);

        // 递归转换左子节点
        if (nestedNode.getLeftChild() != null) {
            MyNode<K, V> leftNode = convertFromMongoDbNestedNode(
                    nestedNode.getLeftChild(), node);
            node.setLeft(leftNode != null ? leftNode : nil);
        } else {
            node.setLeft(nil);
        }

        // 递归转换右子节点
        if (nestedNode.getRightChild() != null) {
            MyNode<K, V> rightNode = convertFromMongoDbNestedNode(
                    nestedNode.getRightChild(), node);
            node.setRight(rightNode != null ? rightNode : nil);
        } else {
            node.setRight(nil);
        }

        return node;
    }

    /**
     * 类型转换辅助方法
     */
    @SuppressWarnings("unchecked")
    private <T> T convertValue(String value, Class<T> targetClass) {
        if (value == null) {
            return null;
        }

        if (targetClass == String.class) {
            return (T) value;
        } else if (targetClass == Integer.class || targetClass == int.class) {
            return (T) Integer.valueOf(value);
        } else if (targetClass == Long.class || targetClass == long.class) {
            return (T) Long.valueOf(value);
        } else if (targetClass == Double.class || targetClass == double.class) {
            return (T) Double.valueOf(value);
        } else if (targetClass == Boolean.class || targetClass == boolean.class) {
            return (T) Boolean.valueOf(value);
        }

        // 其他类型可以根据需要扩展
        throw new IllegalArgumentException("Unsupported type conversion: " + targetClass.getName());
    }

    /**
     * 辅助方法：使用反射设置根节点
     */
    private void setRoot(RBTree<K, V> tree, MyNode<K, V> rootNode) throws Exception {
        java.lang.reflect.Field rootField = RBTree.class.getDeclaredField("root");
        rootField.setAccessible(true);
        rootField.set(tree, rootNode);
    }

    /**
     * 辅助方法：使用反射设置大小
     */
    private void setSize(RBTree<K, V> tree, int size) throws Exception {
        java.lang.reflect.Field sizeField = RBTree.class.getDeclaredField("size");
        sizeField.setAccessible(true);
        sizeField.set(tree, size);
    }
    
    /**
     * 查找包含特定key节点的所有树
     * 
     * @param key 要搜索的节点key
     * @return 包含指定key节点的所有树的Flux流
     */
    public Flux<RBTree<K, V>> findTreesByNodeKey(K key) {
        if (treeRepository == null) {
            return Flux.error(new IllegalStateException("TreeRepository is not initialized."));
        }
        
        return treeRepository.findByNodeKey(key.toString())
            .flatMap(dbTree -> {
                try {
                    // 从嵌套结构构建树
                    MyNode<K, V> rootNode = convertFromMongoDbNestedNode(
                            dbTree.getRootNode(), null);
    
                    // 创建树实例
                    RBTree<K, V> tree = new RBTree<>();
                    // 使用反射设置根节点和大小
                    setRoot(tree, rootNode);
                    setSize(tree, dbTree.getSize());
    
                    return Mono.just(tree);
                } catch (Exception e) {
                    return Mono.error(new RuntimeException("Failed to load tree from nested structure", e));
                }
            });
    }
}