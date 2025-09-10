package algorithms.sort;

public class QuickSort implements Sort {
    @Override
    public void sort(int[] a) {
        sort(a, 0, a.length - 1);
    }
    private void sort(int[] a, int lo, int hi) {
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
        int j = partition(a, lo, hi);
        sort(a, lo, j - 1);
        sort(a, j + 1, hi);
    }
    private int partition(int[] a, int lo, int hi) {
        // a[i] > a[lo] a[j] < a[lo]
        // i之前的元素都小于等于a[lo],j之后的元素都大于等于a[lo]
        // a[i] > a[lo] || i == hi    a[j] < a[lo] || j == lo
        int i = lo;
        int j = hi + 1;
        while (true) {
            while (a[++i] <= a[lo]) {
                if (i == hi) break;
            }
            while (a[--j] >= a[lo]) {
                if (j == lo) break;
            }
            if (i >= j) {
                break;
            }
            swap(a, i, j);
        }
        swap(a, j, lo);
        return j;
    }
    private void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
