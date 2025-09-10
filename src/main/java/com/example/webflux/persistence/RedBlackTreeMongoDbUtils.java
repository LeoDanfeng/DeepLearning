package com.example.webflux.persistence;

import com.example.webflux.repos.ReactiveMongoDbTreeInfoRepository;
import com.example.webflux.repos.ReactiveMongoDbTreeNodeRepository;
import struct.map.MyNode;
import struct.map.RBTree;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class RedBlackTreeMongoDbUtils<K extends Comparable<K>, V> {
    private final ReactiveMongoDbTreeNodeRepository nodeRepository;
    private final ReactiveMongoDbTreeInfoRepository treeInfoRepository;

    public RedBlackTreeMongoDbUtils(
            ReactiveMongoDbTreeNodeRepository nodeRepository,
            ReactiveMongoDbTreeInfoRepository treeInfoRepository) {
        this.nodeRepository = nodeRepository;
        this.treeInfoRepository = treeInfoRepository;
    }

    // 将红黑树保存到MongoDB
    public Mono<String> saveTreeToMongoDb(RBTree<K, V> tree, String treeName) {
        String treeId = UUID.randomUUID().toString();
        Map<MyNode<K, V>, String> nodeIdMap = new HashMap<>();

        // 先保存根节点信息
        MongoDbTreeInfo treeInfo = new MongoDbTreeInfo();
        treeInfo.setId(treeId);
        treeInfo.setName(treeName);
        treeInfo.setSize(tree.size());
        treeInfo.setCreatedAt(LocalDateTime.now());
        treeInfo.setUpdatedAt(LocalDateTime.now());

        // 遍历所有节点并转换为MongoDB文档
        return Flux.fromIterable(tree.getAllNodes())
                .map(node -> convertToMongoDbNode(node, treeId, nodeIdMap))
                .flatMap(nodeRepository::save)
                .collectList()
                .flatMap(savedNodes -> {
                    // 设置根节点ID
                    if (!savedNodes.isEmpty()) {
                        // 找到根节点
                        String rootNodeId = savedNodes.stream()
                                .filter(node -> node.getParentId() == null)
                                .findFirst()
                                .map(MongoDbTreeNode::getId)
                                .orElse(null);
                        treeInfo.setRootNodeId(rootNodeId);
                    }
                    return treeInfoRepository.save(treeInfo);
                })
                .map(MongoDbTreeInfo::getId);
    }

    // 从MongoDB加载红黑树
    public Mono<RBTree<K, V>> loadTreeFromMongoDb(String treeId, Class<K> keyClass, Class<V> valueClass) {
        Mono<MongoDbTreeInfo> treeInfoMono = treeInfoRepository.findById(treeId);
        Flux<MongoDbTreeNode> nodesFlux = nodeRepository.findByTreeId(treeId);

        return Mono.zip(treeInfoMono, nodesFlux.collectList())
                .flatMap(tuple -> {
                    MongoDbTreeInfo treeInfo = tuple.getT1();
                    Map<String, MongoDbTreeNode> nodeMap = new HashMap<>();

                    // 创建节点映射
                    tuple.getT2().forEach(node -> nodeMap.put(node.getId(), node));

                    // 重建树
                    MyNode<K, V> rootNode = buildTreeFromNodes(nodeMap.get(treeInfo.getRootNodeId()), nodeMap, keyClass, valueClass, true);

                    @SuppressWarnings("unchecked")
                    RBTree<K, V> tree = (RBTree<K, V>) RBTree.restoreTreeStructure(rootNode);

                    return Mono.just(tree);
                });
    }

    // 将EzNode转换为MongoDbTreeNode
    private MongoDbTreeNode convertToMongoDbNode(
            MyNode<K, V> node, String treeId, Map<MyNode<K, V>, String> nodeIdMap) {
        if (node == null || node == MyNode.NIL) {
            return null;
        }

        String nodeId = nodeIdMap.computeIfAbsent(node, k -> UUID.randomUUID().toString());

        MongoDbTreeNode dbNode = new MongoDbTreeNode();
        dbNode.setId(nodeId);
        dbNode.setTreeId(treeId);
        dbNode.setKey(node.getKey().toString());
        dbNode.setValue(node.getValue() != null ? node.getValue().toString() : null);
        dbNode.setColor(node.isColor());

        // 设置父节点ID
        if (node.getParent() != null && node.getParent() != MyNode.NIL) {
            dbNode.setParentId(nodeIdMap.computeIfAbsent(node.getParent(), k -> UUID.randomUUID().toString()));
        }

        // 设置左子节点ID
        if (node.getLeft() != null && node.getLeft() != MyNode.NIL) {
            dbNode.setLeftChildId(nodeIdMap.computeIfAbsent(node.getLeft(), k -> UUID.randomUUID().toString()));
        }

        // 设置右子节点ID
        if (node.getRight() != null && node.getRight() != MyNode.NIL) {
            dbNode.setRightChildId(nodeIdMap.computeIfAbsent(node.getRight(), k -> UUID.randomUUID().toString()));
        }

        return dbNode;
    }

    // 从MongoDB节点重建红黑树
    private MyNode<K, V> buildTreeFromNodes(
            MongoDbTreeNode dbNode,
            Map<String, MongoDbTreeNode> nodeMap,
            Class<K> keyClass,
            Class<V> valueClass,
            boolean isRoot
    ) {
        if (dbNode == null) {
            return null;
        }

        @SuppressWarnings("unchecked")
        MyNode<K, V> nil = (MyNode<K, V>) MyNode.NIL;

        // 转换键和值
        K key = convertValue(dbNode.getKey(), keyClass);
        V value = dbNode.getValue() != null ? convertValue(dbNode.getValue(), valueClass) : null;

        // 创建节点但不使用put方法，避免触发自动平衡
        MyNode<K, V> node = new MyNode<>(key, value);
        node.setColor(dbNode.isColor()); // 保留原始颜色

        // 直接设置树的根节点（只在第一次调用时设置）
        if (isRoot) {
            node.setParent(nil);
        }

        // 递归处理左子节点
        if (dbNode.getLeftChildId() != null) {
            MongoDbTreeNode leftDbNode = nodeMap.get(dbNode.getLeftChildId());
            // 递归构建左子树并获取返回的节点
            MyNode<K, V> leftNode = buildTreeFromNodes(leftDbNode, nodeMap, keyClass, valueClass, false);
            if (leftNode != null) {
                node.setLeft(leftNode);
                leftNode.setParent(node);
            } else {
                node.setLeft(nil);
            }
        } else {
            node.setLeft(nil);
        }

        // 递归处理右子节点
        if (dbNode.getRightChildId() != null) {
            MongoDbTreeNode rightDbNode = nodeMap.get(dbNode.getRightChildId());
            // 递归构建右子树并获取返回的节点
            MyNode<K, V> rightNode = buildTreeFromNodes(rightDbNode, nodeMap, keyClass, valueClass, false);
            if (rightNode != null) {
                node.setRight(rightNode);
                rightNode.setParent(node);
            } else {
                node.setRight(nil);
            }
        } else {
            node.setRight(nil);
        }

        return node;
    }

    // 类型转换辅助方法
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
}