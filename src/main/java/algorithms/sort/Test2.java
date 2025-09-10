package algorithms.sort;

import java.util.List;

public class Test2 {
    public static void main(String[] args) {
        TestUtil.performanceCompare(TestUtil.repeatedArrayOfRate(1000000, 0.1), // 重复数组
                List.of(new SystemSort(), new TimSort(), new HeapSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort()));

//        TestUtil.performanceCompare(TestUtil.repeatedArrayOfRate(1000000, 0.3), // 重复数组
//                List.of(new SystemSort(), new TimSort(), new HeapSort(), new AmericanFlagSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort()));
//
//        TestUtil.performanceCompare(TestUtil.repeatedArrayOfRate(1000000, 0.5), // 重复数组
//                List.of(new SystemSort(), new TimSort(), new HeapSort(), new AmericanFlagSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort()));
//
//        TestUtil.performanceCompare(TestUtil.repeatedArrayOfRate(1000000, 0.7), // 重复数组
//                List.of(new SystemSort(), new TimSort(), new HeapSort(), new AmericanFlagSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort()));
//
//        TestUtil.performanceCompare(TestUtil.repeatedArrayOfRate(1000000, 0.9), // 重复数组
//                List.of(new SystemSort(), new TimSort(), new HeapSort(), new AmericanFlagSort(), new QuickSort(), new QuickBentleyMcIlroySort(), new MergeSort()));

    }
}
