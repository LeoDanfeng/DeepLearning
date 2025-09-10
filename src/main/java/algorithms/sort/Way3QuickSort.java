package algorithms.sort;

public class Way3QuickSort implements Sort {
    @Override
    public void sort(int[] a) {
        way3sort(a, 0, a.length - 1);
    }

    private void way3sort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        // 三数取中优化基准选择
        if (hi - lo > 10) {
            int mid = lo + (hi - lo) / 2;
            // 将中位数移到lo位置作为基准
            if (a[mid] < a[lo]) swap(a, lo, mid);
            if (a[hi] < a[lo]) swap(a, lo, hi);
            if (a[hi] < a[mid]) swap(a, mid, hi);
            swap(a, lo, mid);
        }
        int[] j = way3partition(a, lo, hi);
        way3sort(a, lo, j[0] - 1);
        way3sort(a, j[1] + 1, hi);
    }

    private int[] way3partition(int[] a, int lo, int hi) {
        int pivot = a[lo];
        int lt = lo;      // less than 指针
        int gt = hi;      // greater than 指针
        int i = lo;       // current element 指针

        while (i <= gt) {
            if (a[i] < pivot) {
                swap(a, lt++, i++);
            } else if (a[i] > pivot) {
                swap(a, i, gt--);
            } else {
                i++;
            }
        }
        return new int[]{lt, gt};
    }

    private void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
