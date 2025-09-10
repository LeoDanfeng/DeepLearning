package algorithms.sort;

public class MergeSort implements Sort {
    @Override
    public void sort(int[] a) {
        sort(a, 0, a.length - 1);
    }

    private void sort(int[] a, int lo, int hi) {
        if (lo >= hi) return;
        int mid = lo + (hi - lo) / 2;
        sort(a, lo, mid);
        sort(a, mid + 1, hi);
        merge(a, lo, mid, hi);
    }

    private void merge(int[] a, int lo, int mid, int hi) {
        int[] aux = new int[hi - lo + 1];
        int h = lo;
        int k = mid + 1;
        for (int i = 0; i < aux.length; i++) {
            if (h > mid) {
                aux[i] = a[k++];
            } else if (k > hi) {
                aux[i] = a[h++];
            } else {
                if (a[h] < a[k]) {
                    aux[i] = a[h++];
                } else {
                    aux[i] = a[k++];
                }
            }
        }
        System.arraycopy(aux, 0, a, lo, aux.length);
    }
}
