package algorithms.sort;

public class TimSort implements Sort {
    private static final int MIN_MERGE = 32;
    private int[] a;
    private int[] temp;

    @Override
    public void sort(int[] a) {
        if (a.length < 2) return;

        this.a = a;
        this.temp = new int[a.length];
        timSort(0, a.length - 1);
    }

    private void timSort(int lo, int hi) {
        int n = hi - lo + 1;

        // 小数组使用二分插入排序
        if (n < MIN_MERGE) {
            binaryInsertionSort(lo, hi);
            return;
        }

        // 大数组使用归并排序
        int mid = lo + (hi - lo) / 2;
        timSort(lo, mid);
        timSort(mid + 1, hi);
        merge(lo, mid, hi);
    }

    /**
     * 二分插入排序
     */
    private void binaryInsertionSort(int lo, int hi) {
        for (int i = lo + 1; i <= hi; i++) {
            int key = a[i];
            int insertPos = binarySearch(lo, i - 1, key);

            // 移动元素
            for (int j = i - 1; j >= insertPos; j--) {
                a[j + 1] = a[j];
            }
            a[insertPos] = key;
        }
    }

    /**
     * 二分查找插入位置
     */
    private int binarySearch(int lo, int hi, int key) {
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (a[mid] > key) {
                hi = mid - 1;
            } else {
                lo = mid + 1;
            }
        }
        return lo;
    }

    /**
     * 归并两个已排序的子数组
     */
    private void merge(int lo, int mid, int hi) {
        // 如果已经有序，无需合并
        if (a[mid] <= a[mid + 1]) {
            return;
        }

        // 复制到临时数组
        for (int i = lo; i <= hi; i++) {
            temp[i] = a[i];
        }

        int i = lo, j = mid + 1;
        for (int k = lo; k <= hi; k++) {
            if (i > mid) {
                a[k] = temp[j++];
            } else if (j > hi) {
                a[k] = temp[i++];
            } else if (temp[j] < temp[i]) {
                a[k] = temp[j++];
            } else {
                a[k] = temp[i++];
            }
        }
    }
}
