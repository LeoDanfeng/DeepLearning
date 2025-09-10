package struct;

import struct.list.EzList;
import struct.map.MyMap;
import struct.map.RBTree;

import java.util.Random;

public class TestUtil {

    public static void fill(EzList<Integer> ezList, int count) {
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            ezList.add(random.nextInt(count));
        }
    }

    public static void fill(MyMap<Integer, Integer> myMap, int count) {
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            int i1 = random.nextInt(count);
            myMap.put(i1, i1);
        }
    }

    public static void del(EzList<Integer> ezList, int count) {
        assert count <= ezList.size();
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            ezList.remove(random.nextInt(ezList.size()));
        }
    }

    public static void del(MyMap<Integer, Integer> myMap, int count) {
        assert count <= myMap.size();
        Random random = new Random();
        for (int i = 0; i < count; i++) {
            myMap.remove(random.nextInt(500));
        }
    }

    public static void print(EzList<Integer> ezList) {
        ezList.forEach(System.out::println);
    }

    public static void print(RBTree<Integer, Integer> ezTreeMap) {
        ezTreeMap.forEach((node) -> System.out.println(node.getKey() + ":" + node.getValue()));
    }
}
