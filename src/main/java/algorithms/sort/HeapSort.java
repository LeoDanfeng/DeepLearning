package algorithms.sort;

public class HeapSort implements Sort {
    @Override
    public void sort(int[] a) {
        int n = a.length;

        // 1. 构建最大堆（从最后一个非叶子节点开始）
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(a, n, i);
        }

        // 2. 逐个从堆顶取出元素放到数组末尾
        for (int i = n - 1; i > 0; i--) {
            // 将堆顶（最大值）与末尾元素交换
            exch(a, 0, i);

            // 重新调整堆（堆大小减1）
            heapify(a, i, 0);
        }
    }

    /**
     * 调整堆，使其满足最大堆性质
     *
     * @param a        数组
     * @param heapSize 堆的大小
     * @param root     根节点索引
     */
    private void heapify(int[] a, int heapSize, int root) {
        int largest = root;        // 假设根节点最大
        int left = 2 * root + 1;   // 左子节点
        int right = 2 * root + 2;  // 右子节点

        // 如果左子节点存在且大于根节点
        if (left < heapSize && a[left] > a[largest]) {
            largest = left;
        }

        // 如果右子节点存在且大于当前最大节点
        if (right < heapSize && a[right] > a[largest]) {
            largest = right;
        }

        // 如果最大节点不是根节点，则交换并继续调整
        if (largest != root) {
            exch(a, root, largest);

            // 递归调整受影响的子树
            heapify(a, heapSize, largest);
        }
    }

    /**
     * 交换数组中两个元素
     */
    private void exch(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
