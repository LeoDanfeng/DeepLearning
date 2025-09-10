package struct.list;

import struct.TestUtil;

public class Test {
    public static void main(String[] args) {
        EzList<Integer> list = new QuickSearchList<>();
        TestUtil.fill(list, 20);
        TestUtil.del(list, 10);
    }
}
