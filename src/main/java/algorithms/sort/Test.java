package algorithms.sort;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        System.out.println("random data set ====");
        TestUtil.performanceCompare(TestUtil.randomArray(1000000),
                List.of(new SystemSort(), new TimSort(), new HeapSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort())); // 随机数组
        System.out.println("part sorted data set ====");
        TestUtil.performanceCompare(TestUtil.partSortedArray(1000000),
                List.of(new SystemSort(), new TimSort(), new HeapSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort())); // 顺序数组
        System.out.println("sorted data set ====");
        TestUtil.performanceCompare(TestUtil.sortedArray(1000000),
                List.of(new SystemSort(), new TimSort(), new HeapSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort())); // 顺序数组
        System.out.println("reverse sorted data set ====");
        TestUtil.performanceCompare(TestUtil.reverseSortedArray(1000000), // 逆序数组
                List.of(new SystemSort(), new TimSort(), new HeapSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort()));
        System.out.println("repeated data set ====");
        TestUtil.performanceCompare(TestUtil.repeatedArray(1000000), // 重复数组
                List.of(new SystemSort(), new TimSort(), new HeapSort(), new QuickBentleyMcIlroySort(), new MergeSort())); // new QuickSort() 普通快速排序无法排序多重复值数组
    }
}
