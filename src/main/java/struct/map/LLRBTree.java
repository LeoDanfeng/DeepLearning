package struct.map;

import java.util.*;

public class LLRBTree<K extends Comparable<K>, V> implements MyMap<K, V> {
    @SuppressWarnings("unchecked")
    private final MyNode<K, V> nil = (MyNode<K, V>) MyNode.NIL;
    private static final int LEFT = 1;
    private static final int RIGHT = 2;
    private MyNode<K, V> root;
    private int size;

    @Override
    public void put(K key, V value) {
        if (root == null) {
            size++;
            root = new MyNode<>(key, value);
            root.setBlack();
            return;
        }
        root = putNode(root, key, value);
        root.setBlack();
    }

    @Override
    public V get(K key) {
        MyNode<K, V> node = getNode(key);
        return node == null ? null : node.getValue();
    }

    @Override
    public void remove(K key) {
        MyNode<K, V> x = getNode(key);
        if (x == null) return;
        if (root.getLeft().isBlack()) {
            root.setRed();
        }
        root = delNode(root, key);
        if (isNil(root)) {
            root = null;
        } else {
            root.setBlack();
        }
    }

    @Override
    public boolean contains(K key) {
        return getNode(key) != null;
    }

    @Override
    public int size() {
        return size;
    }

    private MyNode<K, V> delNode(MyNode<K, V> x, K key) {
        // variant(不变量): x is red or x.left is red
        assert (x.isRed() || x.getLeft().isRed());
        if (compare(key, x.getKey()) < 0) {
            if (x.getLeft().isBlack() && (isNil(x.getLeft()) || x.getLeft().getLeft().isBlack())) {
                x = moveRedLeft(x);
            }
            x.setLeft(delNode(x.getLeft(), key));
        } else {
            // 如果红节点是x.left,将红节点移到右子树
            if (x.getLeft().isRed()) {
                x = rightRotate(x);
            }
            assert (x.isRed() || x.getRight().isRed());
            if (compare(key, x.getKey()) == 0) {
                if (!isNil(x.getRight())) {
                    MyNode<K, V> successor = successor(x);
                    x.setKey(successor.getKey());
                    x.setValue(successor.getValue());
                    if (x.getRight().isBlack() && (isNil(x.getRight()) || x.getRight().getLeft().isBlack())) {
                        x = moveRedRight(x);
                    }
                    x.setRight(delNode(x.getRight(), successor.getKey()));
                } else {
                    x = x.getLeft();
                    size--;
                }
            } else if (compare(key, x.getKey()) > 0) {
                if (x.getRight().isBlack() && (isNil(x.getRight()) || x.getRight().getLeft().isBlack())) {
                    x = moveRedRight(x);
                }
                x.setRight(delNode(x.getRight(), key));
            }
        }
        return isNil(x) ? nil : fixUp(x);
    }

    private MyNode<K, V> putNode(MyNode<K, V> x, K key, V value) {
        if (isNil(x)) {
            size++;
            return new MyNode<>(key, value);
        }
        if (compare(key, x.getKey()) == 0) {
            x.setValue(value);
        } else if (compare(key, x.getKey()) < 0) {
            x.setLeft(putNode(x.getLeft(), key, value));
        } else if (compare(key, x.getKey()) > 0) {
            x.setRight(putNode(x.getRight(), key, value));
        }
        return fixUp(x);
    }

    private MyNode<K, V> getNode(K key) {
        MyNode<K, V> x = root;
        if (x == null) return null;
        while (!isNil(x)) {
            if (compare(key, x.getKey()) == 0) {
                return x;
            }
            if (compare(key, x.getKey()) < 0) {
                x = x.getLeft();
            } else {
                x = x.getRight();
            }
        }
        return null;
    }

    /**
     * the biggest node in the left subtree
     */
    private MyNode<K, V> predecessor(MyNode<K, V> node) {
        MyNode<K, V> x = node.getLeft();
        if (isNil(x)) return x;
        while (!isNil(x.getRight())) {
            x = x.getRight();
        }
        return x;
    }

    /**
     * the smallest node in the right subtree
     */
    private MyNode<K, V> successor(MyNode<K, V> node) {
        MyNode<K, V> x = node.getRight();
        if (isNil(x)) return x;
        while (!isNil(x.getLeft())) {
            x = x.getLeft();
        }
        return x;
    }

    private MyNode<K, V> leftRotate(MyNode<K, V> x) {
        MyNode<K, V> h = x.getRight();
        x.setRight(h.getLeft());
        h.setLeft(x);
        swapColor(x, h);
        return h;
    }

    private MyNode<K, V> rightRotate(MyNode<K, V> x) {
        MyNode<K, V> h = x.getLeft();
        x.setLeft(h.getRight());
        h.setRight(x);
        swapColor(x, h);
        return h;
    }

    private MyNode<K, V> moveRedLeft(MyNode<K, V> x) {
        // 将一个红色节点移到左子树
        assert x.isRed();
        flipColors(x);

        // 如果右子节点的左子节点是红色，则需要右旋右子节点 （修复连续双红）
        if (!isNil(x.getRight()) && x.getRight().getLeft().isRed()) {
            x.setRight(rightRotate(x.getRight()));
            x = leftRotate(x);
            flipColors(x);
        }

        return x;
    }

    private MyNode<K, V> moveRedRight(MyNode<K, V> x) {
        // 将一个红色节点移到右子树
        assert x.isRed();
        flipColors(x);

        // 如果左子节点的左子节点是红色，则需要左旋左子节点（修复连续双红）
        if (!isNil(x.getLeft()) && x.getLeft().getLeft().isRed()) {
            x = rightRotate(x);
            flipColors(x);
        }

        return x;
    }

    private MyNode<K, V> fixUp(MyNode<K, V> x) {
        if (x.getRight().isRed()) {
            x = leftRotate(x);
        }
        if (x.getLeft().isRed() && x.getLeft().getLeft().isRed()) {
            x = rightRotate(x);
        }
        if (x.getLeft().isRed() && x.getRight().isRed()) {
            flipColors(x);
        }
        return x;
    }

    private void flipColors(MyNode<K, V> x) {
        x.flipColor();
        if (!isNil(x.getLeft())) x.getLeft().flipColor();
        if (!isNil(x.getRight())) x.getRight().flipColor();
    }

    private void swapColor(MyNode<K, V> x, MyNode<K, V> y) {
        boolean color = x.isColor();
        x.setColor(y.isColor());
        y.setColor(color);
    }

    private boolean isNil(MyNode<K, V> x) {
        return x == nil;
    }

    private int compare(K x, K y) {
        if (x == null) {
            if (y == null) return 0;
            return -1;
        }
        if (y == null) {
            return 1;
        }
        return x.compareTo(y);
    }

    public boolean isRBTree() {
        if (root == null) {
            System.out.println("树为空，视为合法");
            return true;
        }

        // 1. 根节点必须是黑色
        if (root.isRed()) {
            System.out.println("❌ 根节点不是黑色");
            return false;
        }

        if (nil.isRed()) {
            System.out.println("❌ nil节点不是黑色");
            return false;
        }

        // 2. 递归检查每条路径的黑色节点数量是否一致，并检查不能有两个连续红色节点
        int blackHeight = 0;
        MyNode<K, V> x = root;
        while (!isNil(x)) {
            if (x.isBlack()) {
                blackHeight++;
            }
            x = x.getLeft();
        }
        boolean isValid = checkBlackHeightAndRedNodes(root, blackHeight);

        if (!isValid) {
            return false;
        }

        System.out.println("✅ 所有红黑树性质均满足");
        return true;
    }

    private boolean checkBlackHeightAndRedNodes(MyNode<K, V> node, int blackHeight) {
        if (isNil(node)) {
            return blackHeight == 0;
        }

        // 检查当前节点是否违反红黑规则
        if (node.isRed()) {
            if (node.getLeft().isRed()) {
                System.out.println("❌ 连续红色节点：" + node.getKey() + " 和左子节点 " + node.getLeft().getKey());
                return false;
            }
            if (node.getRight().isRed()) {
                System.out.println("❌ 连续红色节点：" + node.getKey() + " 和右子节点 " + node.getRight().getKey());
                return false;
            }
        }

        int subHeight = node.isRed() ? blackHeight : blackHeight - 1;

        // 递归检查左右子树
        if (!checkBlackHeightAndRedNodes(node.getLeft(), subHeight)) {
            if (node == root)
                System.out.println("❌ 黑高不一致");
            return false;
        }
        if (!checkBlackHeightAndRedNodes(node.getRight(), subHeight)) {
            if (node == root)
                System.out.println("❌ 黑高不一致");
            return false;
        }

        if (node == root) {
            System.out.println("✅ 叶子节点到根节点黑高：" + blackHeight);
        }
        return true;
    }

    public void levelOrderTraversal() {
        levelOrderTraversal(root);
    }

    public void levelOrderTraversal(MyNode<K, V> x) {
        if (x == null || isNil(x)) {
            System.out.println("树为空");
            return;
        }

        Queue<MyNode<K, V>> queue = new LinkedList<>();
        queue.offer(x);

        int level = 1; // 当前层数，根节点为第1层

        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // 当前层的节点数
            System.out.println("====== 第 " + level + " 层 ======");

            for (int i = 0; i < levelSize; i++) {
                MyNode<K, V> node = queue.poll();
                if (node != null && !isNil(node)) {
                    // 打印节点信息（key、value、颜色）
                    String color = node.isRed() ? "RED" : "BLACK";
                    System.out.println("Key: " + node.getKey() + ", Color: " + color);

                    // 将子节点加入队列
                    if (!isNil(node.getLeft())) {
                        queue.offer(node.getLeft());
                    }
                    if (!isNil(node.getRight())) {
                        queue.offer(node.getRight());
                    }
                }
            }

            level++; // 层数递增
        }
    }

    @Override
    public Iterator<MyNode<K, V>> iterator() {
        return new Iterator<MyNode<K, V>>() {
            @Override
            public boolean hasNext() {
                return false;
            }

            @Override
            public MyNode<K, V> next() {
                return null;
            }
        };
    }

}
