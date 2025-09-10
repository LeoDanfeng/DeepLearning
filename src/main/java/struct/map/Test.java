package struct.map;

import struct.TestUtil;

public class Test {
    public static void main(String[] args) {
        LLRBTree<Integer, Integer> ezMap = new LLRBTree<>();
        TestUtil.fill(ezMap, 64);
        System.out.println("isBalance? " + ezMap.isRBTree());
        TestUtil.del(ezMap, 64);
        System.out.println("isBalance? " + ezMap.isRBTree());
        ezMap.levelOrderTraversal();
        System.out.println("size: " + ezMap.size());
    }
}
