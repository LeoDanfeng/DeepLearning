package algorithms.sort;

import edu.princeton.cs.algs4.QuickBentleyMcIlroy;
import edu.princeton.cs.algs4.StopwatchCPU;

import java.util.List;
import java.util.Random;

public class TestUtil {

    public static Integer[] intToInteger(int[] a) {
        Integer[] aa = new Integer[a.length];
        for (int i = 0; i < a.length; i++) {
            aa[i] = a[i];
        }
        return aa;
    }

    public static int[] randomArray(int n) {
        Random random = new Random();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = random.nextInt(n);
        }
        return a;
    }

    public static int[] reverseSortedArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = n - 1 - i;
        }
        return a;
    }

    public static int[] sortedArray(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = i;
        }
        return a;
    }

    public static int[] repeatedArray(int n) {
        return new int[n];
    }

    public static int[] repeatedArrayOfRate(int n, double rate) {
        int[] a = randomArray(n);
        int repeatedCount = (int) (n * rate);
        int specific = a[0];
        for (int i = 0; i < repeatedCount; i++) {
            int idx = (int) (Math.random() * n);
            a[idx] = specific;
        }
        return a;
    }

    public static int[] partSortedArray(int n) {
        Random random = new Random();
        int[] a = sortedArray(n);
        for (int i = 0; i < n / 4; i++) {
            int index = random.nextInt(n);
            a[index] = random.nextInt(n);

        }
        return a;
    }

    public static void performanceCompare(int[] a, List<Sort> sorts) {
        // 预热阶段
        int warmupTimes = 1;
        for (int i = 0; i < warmupTimes; i++) {
            for (Sort sort : sorts) {
                int[] warmup = a.clone();
                sort.sort(warmup);
            }
        }

        // 实际测试
        for (Sort sort : sorts) {
            long totalTime = 0;
            double totalCpuTime = 0.0;
            int iterations = 5; // 多次测试取平均值

            for (int i = 0; i < iterations; i++) {
                int[] copy = a.clone();
                long l = System.nanoTime(); // 使用纳秒更精确
                StopwatchCPU timer = new StopwatchCPU();
                sort.sort(copy);
                totalCpuTime += timer.elapsedTime();
                totalTime += (System.nanoTime() - l);
                boolean isSorted = Sort.isSorted(copy);
                if (!isSorted) {
                    System.out.println("排序失败！");
                    return;
                }
            }
            System.out.printf("%s平均耗时%fs, 平均cpu耗时%fs \n",
                    sort.getClass().getName(),
                    totalTime / iterations / (double) 1.0E9F,
                    totalCpuTime / iterations
            );
        }
    }
}
