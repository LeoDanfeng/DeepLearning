package struct.map;

import java.util.*;

public class RBTree<K extends Comparable<K>, V> implements MyMap<K, V> {
    @SuppressWarnings("unchecked")
    private final MyNode<K, V> nil = (MyNode<K, V>) MyNode.NIL;
    private static final int PARENT = 0;
    private static final int LEFT = 1;
    private static final int RIGHT = 2;
    private MyNode<K, V> root;
    private int size;

    public RBTree() {
    }

    @Override
    public void put(K key, V value) {
        MyNode<K, V> x = new MyNode<>(key, value);
        if (put(x)) {
            fixInsert(x);
        }
    }

    @Override
    public void remove(K key) {
        MyNode<K, V> x = getNode(key);
        if (x == null) return;
        // make sure the deleting node has children no more than 2
        if (!isNil(x.getLeft()) && !isNil(x.getRight())) {
            MyNode<K, V> successor = successor(x);
            x.setKey(successor.getKey());
            x.setValue(successor.getValue());
            x = successor;
        }
        if (x == root) {
            root = null;
            return;
        }
        if (!isNil(x.getLeft()) && !isNil(x.getRight())) {
            throw new IllegalStateException("The deleting child has two children");
        }

        // if x is red , remove it without fixation
        if (x.isRed()) {
            transplant(x, nil);
            return;
        }

        // the child node of x that may not be nil
        // if c is not nil. replace x with c and color c with BLACK
        MyNode<K, V> c = !isNil(x.getLeft()) ? x.getLeft() : x.getRight();
        if (!isNil(c)) {
            c.setBlack();
            transplant(x, c);
            return;
        }
        fixDelete(x);
    }

    @Override
    public V get(K key) {
        MyNode<K, V> node = getNode(key);
        return node == null ? null : node.getValue();
    }

    @Override
    public boolean contains(K key) {
        return getNode(key) != null;
    }

    @Override
    public int size() {
        return size;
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

    private boolean put(MyNode<K, V> x) {
        if (root == null) {
            root = x;
            x.setParent(nil);
            size++;
            return true;
        }
        MyNode<K, V> p = root;
        while (true) {
            if (compare(x.getKey(), p.getKey()) < 0) {
                if (isNil(p.getLeft())) {
                    p.setLeft(x);
                    x.setParent(p);
                    size++;
                    return true;
                }
                p = p.getLeft();
            } else if (compare(x.getKey(), p.getKey()) > 0) {
                if (isNil(p.getRight())) {
                    p.setRight(x);
                    x.setParent(p);
                    size++;
                    return true;
                }
                p = p.getRight();
            } else {
                p.setValue(x.getValue());
                return false;
            }
        }
    }

    private void fixInsert(MyNode<K, V> x) {
        while (x.getParent().isRed()) {
            MyNode<K, V> p = x.getParent();
            MyNode<K, V> gp = p.getParent();

            if (p == gp.getLeft()) {
                MyNode<K, V> uncle = gp.getRight();
                if (uncle.isRed()) {
                    p.setBlack();
                    uncle.setBlack();
                    gp.setRed();
                    x = gp;
                    continue;
                }
                if (x == p.getRight()) {
                    p = leftRotate(p);
                    gp = p.getParent();
                }
                p.setBlack();
                gp.setRed();
                rightRotate(gp);
                break;
            } else {
                MyNode<K, V> uncle = gp.getLeft();
                if (uncle.isRed()) {
                    p.setBlack();
                    uncle.setBlack();
                    gp.setRed();
                    x = gp;
                    continue;
                }
                if (x == p.getLeft()) {
                    p = rightRotate(p);
                    gp = p.getParent();
                }
                p.setBlack();
                gp.setRed();
                leftRotate(gp);
                break;
            }
        }
        root.setParent(nil);
        root.setBlack();
    }

    private void fixDelete(MyNode<K, V> x) {
        MyNode<K, V> delNode = x;
        while (x != root && x.isBlack()) {
            if (x == x.getParent().getLeft()) {
                MyNode<K, V> w = x.getParent().getRight();
                if (w.isRed()) {
                    w.setBlack();
                    w.getParent().setRed();
                    leftRotate(w.getParent());
                } else if (w.getRight().isRed()) {
                    w.setColor(w.getParent().isColor());
                    w.getParent().setBlack();
                    w.getRight().setBlack();
                    leftRotate(w.getParent());
                    break;
                } else if (w.getLeft().isRed()) {
                    w.setRed();
                    w.getLeft().setBlack();
                    rightRotate(w);
                } else {
                    if (w.getParent().isRed()) {
                        w.setRed();
                        w.getParent().setBlack();
                        break;
                    }
                    w.setRed();
                    x = x.getParent();
                }
            } else {
                MyNode<K, V> w = x.getParent().getLeft();
                if (w.isRed()) {
                    w.setBlack();
                    w.getParent().setRed();
                    rightRotate(w.getParent());
                } else if (w.getLeft().isRed()) {
                    w.setColor(w.getParent().isColor());
                    w.getParent().setBlack();
                    w.getLeft().setBlack();
                    rightRotate(w.getParent());
                    break;
                } else if (w.getRight().isRed()) {
                    w.setRed();
                    w.getRight().setBlack();
                    leftRotate(w);
                } else {
                    if (w.getParent().isRed()) {
                        w.setRed();
                        w.getParent().setBlack();
                        break;
                    }
                    w.setRed();
                    x = x.getParent();
                }
            }
        }
        transplant(delNode, nil);
        root.setParent(nil);
        root.setBlack();
    }

    private void transplant(MyNode<K, V> u, MyNode<K, V> v) {
        if (u == root) {
            root = v;
        } else if (u == u.getParent().getLeft()) {
            u.getParent().setLeft(v);
        } else {
            u.getParent().setRight(v);
        }
        if (!isNil(v)) {
            v.setParent(u.getParent());// 确保这一行存在且正确
        }
    }

    private MyNode<K, V> leftRotate(MyNode<K, V> x) {
        MyNode<K, V> p = x.getParent();
        boolean isRoot = x == root;
        boolean isLeft = p.getLeft() == x;
        MyNode<K, V> nx = x.getRight();
        MyNode<K, V> nr = nx.getLeft();
        setBlood(x, nr, RIGHT);
        setBlood(nr, x, PARENT);

        setBlood(nx, x, LEFT);
        setBlood(x, nx, PARENT);

        setBlood(p, nx, isLeft ? LEFT : RIGHT);
        setBlood(nx, p, PARENT);

        if (isRoot) {
            root = nx;
        }
        return nx;
    }

    private MyNode<K, V> rightRotate(MyNode<K, V> x) {
        MyNode<K, V> p = x.getParent();
        boolean isRoot = x == root;
        boolean isLeft = p.getLeft() == x;
        MyNode<K, V> nx = x.getLeft();
        MyNode<K, V> nl = nx.getRight();

        setBlood(x, nl, LEFT);
        setBlood(nl, x, PARENT);

        setBlood(nx, x, RIGHT);
        setBlood(x, nx, PARENT);

        setBlood(p, nx, isLeft ? LEFT : RIGHT);
        setBlood(nx, p, PARENT);

        if (isRoot) {
            root = nx;
        }

        return nx;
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

    private boolean isNil(MyNode<K, V> node) {
        return node == nil;
    }

    private void setBlood(MyNode<K, V> n1, MyNode<K, V> n2, int blood) {
        if (n1 != null && !isNil(n1)) {
            if (blood == PARENT) {
                n1.setParent(n2);
            } else if (blood == LEFT) {
                n1.setLeft(n2);
            } else if (blood == RIGHT) {
                n1.setRight(n2);
            }
        }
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
            System.out.println("❌ 存在连续红色节点或黑高不一致");
            return false;
        }

        System.out.println("✅ 所有红黑树性质均满足");
        return true;
    }

    private boolean checkBlackHeightAndRedNodes(MyNode<K, V> node, int blackHeight) {
        if (isNil(node)) {
            return blackHeight == 0;
        }

        MyNode<K, V> s = node == node.getParent().getLeft() ? node.getParent().getRight() : node.getParent().getLeft();
        if (node != root && node.isBlack() && (isNil(s) || s == null)) {
            System.out.println("Key: " + node.getKey() + ", Parent Key: " + node.getParent().getKey() + ", sibling: " + null);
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
            return false;
        }
        if (!checkBlackHeightAndRedNodes(node.getRight(), subHeight)) {
            return false;
        }

        if (node == root) {
            System.out.println("✅ 叶子节点到根节点黑高：" + blackHeight);
        }
        return true;
    }


    @Override
    public Iterator<MyNode<K, V>> iterator() {

        return new Iterator<MyNode<K, V>>() {
            int currentIndex = 0;
            final List<MyNode<K, V>> allNodes = getAllNodes();

            @Override
            public boolean hasNext() {
                return currentIndex < allNodes.size();
            }

            @Override
            public MyNode<K, V> next() {
                MyNode<K, V> next = allNodes.get(currentIndex);
                currentIndex++;
                return next;
            }
        };
    }

    public List<MyNode<K, V>> getAllNodes() {
        List<MyNode<K, V>> nodes = new ArrayList<>();
        inOrderToList(root, nodes);
        return nodes;
    }

    private void inOrderToList(MyNode<K, V> node, List<MyNode<K, V>> list) {
        if (isNil(node)) {
            return;
        }
        inOrderToList(node.getLeft(), list);
        list.add(node);
        inOrderToList(node.getRight(), list);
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
                    System.out.println("Key: " + node.getKey() + ", Parent Key: " + node.getParent().getKey() + ", Color: " + color);

                    // 将子节点加入队列
                    if (!isNil(node.getLeft())) {
                        queue.offer(node.getLeft());
                    }
                    if (!isNil(node.getRight())) {
                        queue.offer(node.getRight());
                    }
                    MyNode<K, V> s = node.getParent().getLeft() == node ? node.getParent().getRight() : node.getParent().getLeft();
                    if (node != root && node.isBlack() && isNil(s)) {
                        System.out.println("❌ 存在黑节点没有兄弟节点：" + node.getKey());
                    }
                }
            }

            level++; // 层数递增
        }
    }

    public void printTreeWithLinks() {
        if (root == null || isNil(root)) {
            System.out.println("树为空");
            return;
        }

        int height = getTreeHeight(root);
        int maxLineWidth = (int) Math.pow(2, height + 2);

        Queue<MyNode<K, V>> queue = new LinkedList<>();
        queue.offer(root);

        for (int level = 0; level < height; level++) {
            List<String> lines = new ArrayList<>();
            int levelSize = (int) Math.pow(2, level);
            int firstSpace = maxLineWidth / (level + 1) - 1;
            int betweenSpace = maxLineWidth / (level + 2) * 2;

            StringBuilder levelLine = new StringBuilder();
            StringBuilder linkLine = new StringBuilder();

            for (int i = 0; i < levelSize; i++) {
                MyNode<K, V> node = queue.poll();
                String nodeStr = getNodeString(node);
                levelLine.append(" ".repeat(firstSpace)).append(nodeStr);

                if (i < levelSize / 2) {
                    linkLine.append(" ".repeat(firstSpace - 1))
                            .append(getLeftLink(node))
                            .append(" ".repeat(betweenSpace))
                            .append(getRightLink(node));
                }

                // Enqueue children
                if (node != null && !isNil(node)) {
                    queue.offer(node.getLeft());
                    queue.offer(node.getRight());
                } else {
                    queue.offer(null);
                    queue.offer(null);
                }
            }

            lines.add(levelLine.toString());
            if (level < height - 1) lines.add(linkLine.toString());

            lines.forEach(System.out::println);
        }
    }

    private int getTreeHeight(MyNode<K, V> node) {
        if (node == null || isNil(node)) return 0;
        return 1 + Math.max(getTreeHeight(node.getLeft()), getTreeHeight(node.getRight()));
    }

    private String getNodeString(MyNode<K, V> node) {
        if (node == null || isNil(node)) return "NIL";
        String color = node.isColor() ? "[B]" : "[R]";
        return String.format("%s%s", node.getKey(), color);
    }

    private String getLeftLink(MyNode<K, V> node) {
        return (node != null && !isNil(node.getLeft())) ? " /" : "  ";
    }

    private String getRightLink(MyNode<K, V> node) {
        return (node != null && !isNil(node.getRight())) ? "\\ " : " ";
    }

    /**
     * 返回红黑树的字符串表示
     * 包含树的大小和所有键值对
     */
    @Override
    public String toString() {
        List<MyNode<K, V>> nodes = getAllNodes();

        if (nodes.isEmpty()) {
            return "EzTreeMap[empty]";
        }

        // 按key排序节点以提供一致的字符串表示
        StringBuilder sb = new StringBuilder();
        sb.append("EzTreeMap[size=").append(size).append(", entries=[");

        boolean first = true;
        // 先收集所有节点，再按键排序
        Map<K, V> tempMap = new TreeMap<>();
        for (MyNode<K, V> node : nodes) {
            tempMap.put(node.getKey(), node.getValue());
        }

        for (Map.Entry<K, V> entry : tempMap.entrySet()) {
            if (!first) {
                sb.append(", ");
            }
            sb.append(entry.getKey()).append("=").append(entry.getValue());
            first = false;
        }

        sb.append("]]");
        return sb.toString();
    }

    /**
     * 比较两个红黑树是否相等
     * 基于树中包含的键值对进行比较
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        @SuppressWarnings("unchecked")
        RBTree<K, V> other = (RBTree<K, V>) obj;

        // 先比较大小
        if (size != other.size) {
            return false;
        }

        // 比较所有键值对
        List<MyNode<K, V>> thisNodes = getAllNodes();
        List<MyNode<K, V>> otherNodes = other.getAllNodes();

        // 创建映射进行快速查找
        Map<K, V> thisMap = new HashMap<>();
        Map<K, V> otherMap = new HashMap<>();

        for (MyNode<K, V> node : thisNodes) {
            thisMap.put(node.getKey(), node.getValue());
        }

        for (MyNode<K, V> node : otherNodes) {
            otherMap.put(node.getKey(), node.getValue());
        }

        return thisMap.equals(otherMap);
    }

    /**
     * 计算红黑树的哈希码
     * 基于树中包含的所有键值对计算
     */
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;

        // 使用TreeMap来确保按键排序，保证哈希码计算的一致性
        Map<K, V> sortedMap = new TreeMap<>();
        List<MyNode<K, V>> nodes = getAllNodes();

        for (MyNode<K, V> node : nodes) {
            sortedMap.put(node.getKey(), node.getValue());
        }

        // 计算哈希码，遵循标准Map的哈希码计算方式
        for (Map.Entry<K, V> entry : sortedMap.entrySet()) {
            result = prime * result + (entry.getKey() == null ? 0 : entry.getKey().hashCode());
            result = prime * result + (entry.getValue() == null ? 0 : entry.getValue().hashCode());
        }

        return result;
    }

    /**
     * 生成详细的树结构可视化字符串
     * 提供树的完整层次结构视图
     */
    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("EzTreeMap\n");
        sb.append("Size: " + size + "\n");
        sb.append("Structure: \n");

        if (size > 0 && root != nil) {
            // 调用辅助方法打印树结构
            printTreeStructure(root, 0, sb);
        }

        return sb.toString();
    }

    /**
     * 递归打印树结构的辅助方法
     */
    private void printTreeStructure(MyNode<K, V> node, int level, StringBuilder sb) {
        if (node == nil) {
            return;
        }

        // 先打印右子树（在上方）
        if (node.getRight() != nil) {
            printTreeStructure(node.getRight(), level + 1, sb);
        }

        // 打印当前节点
        sb.append(" ".repeat(level * 4))
                .append("[ ")
                .append(node.getKey())
                .append("=")
                .append(node.getValue())
                .append(" (")
                .append(node.isRed() ? "R" : "B")
                .append(") ]\n");

        // 再打印左子树（在下方）
        if (node.getLeft() != nil) {
            printTreeStructure(node.getLeft(), level + 1, sb);
        }
    }

    public MyNode<K, V> getRoot() {
        return root;
    }

    private RBTree(MyNode<K, V> root, String permitCode) {
        if (!Objects.equals("Don't call it Unless you use it to restore a tree structure", permitCode)) {
            throw new IllegalArgumentException("Oops! This constructor can only be called when needed to construct from an existed EzTreeMap");
        }
        this.root = root;
        this.size = getAllNodes().size();
        if (!isRBTree()) {
            throw new IllegalStateException("Current TreeMap is not a RB tree");
        }
    }

    public static RBTree<?, ?> restoreTreeStructure(MyNode<?, ?> root) {
        return new RBTree<>(root, "Don't call it Unless you use it to restore a tree structure");
    }

}
