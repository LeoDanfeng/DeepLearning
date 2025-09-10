package algorithms.sort;

import edu.princeton.cs.algs4.StdOut;

public class QuickBentleyMcIlroySort implements Sort{
    @Override
    public void sort(int[] a) {
        actualSort(a);
    }

    private static final int INSERTION_SORT_CUTOFF = 8;
    private static final int MEDIAN_OF_3_CUTOFF = 40;

    public static void actualSort(int[] a) {
        sort(a, 0, a.length - 1);
    }

    private static void sort(int[] a, int lo, int hi) {
        int n = hi - lo + 1;
        if (n <= 8) {
            insertionSort(a, lo, hi);
        } else {
            if (n <= 40) {
                int m = median3(a, lo, lo + n / 2, hi);
                exch(a, m, lo);
            } else {
                int eps = n / 8;
                int mid = lo + n / 2;
                int m1 = median3(a, lo, lo + eps, lo + eps + eps);
                int m2 = median3(a, mid - eps, mid, mid + eps);
                int m3 = median3(a, hi - eps - eps, hi - eps, hi);
                int ninther = median3(a, m1, m2, m3);
                exch(a, ninther, lo);
            }

            int i = lo;
            int j = hi + 1;
            int p = lo;
            int q = hi + 1;
            int v = a[lo];

            while(true) {
                ++i;
                if (!less(a[i], v) || i == hi) {
                    do {
                        --j;
                    } while(less(v, a[j]) && j != lo);

                    if (i == j && eq(a[i], v)) {
                        ++p;
                        exch(a, p, i);
                    }

                    if (i >= j) {
                        i = j + 1;

                        for(int k = lo; k <= p; ++k) {
                            exch(a, k, j--);
                        }

                        for(int k = hi; k >= q; --k) {
                            exch(a, k, i++);
                        }

                        sort(a, lo, j);
                        sort(a, i, hi);
                        return;
                    }

                    exch(a, i, j);
                    if (eq(a[i], v)) {
                        ++p;
                        exch(a, p, i);
                    }

                    if (eq(a[j], v)) {
                        --q;
                        exch(a, q, j);
                    }
                }
            }
        }
    }

    private static void insertionSort(int[] a, int lo, int hi) {
        for(int i = lo; i <= hi; ++i) {
            for(int j = i; j > lo && less(a[j], a[j - 1]); --j) {
                exch(a, j, j - 1);
            }
        }

    }

    private static int median3(int[] a, int i, int j, int k) {
        return less(a[i], a[j]) ? (less(a[j], a[k]) ? j : (less(a[i], a[k]) ? k : i)) : (less(a[k], a[j]) ? j : (less(a[k], a[i]) ? k : i));
    }

    private static boolean less(int v, int w) {
        return v < w;
    }

    private static boolean eq(int v, int w) {
        return v == w;
    }

    private static void exch(int[] a, int i, int j) {
        int swap = a[i];
        a[i] = a[j];
        a[j] = swap;
    }
}
