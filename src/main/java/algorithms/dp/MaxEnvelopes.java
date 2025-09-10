package algorithms.dp;

import java.util.*;

public class MaxEnvelopes {

    public int maxEnvelopes(int[][] envelopes) {
        if (envelopes == null || envelopes.length == 0) {
            return 0;
        }

        // 按宽度升序排序，如果宽度相同则按高度降序排序
        Arrays.sort(envelopes, (a, b) -> {
            if (a[0] != b[0]) {
                return a[0] - b[0]; // 宽度升序
            } else {
                return b[1] - a[1]; // 高度降序
            }
        });

        // 在高度上寻找最长递增子序列，使用二分查找优化
        int n = envelopes.length;
        // tails[i] 表示长度为 i+1 的递增子序列的末尾元素的最小值
        int[] tails = new int[n];
        int size = 0;

        for (int i = 0; i < n; i++) {
            int height = envelopes[i][1];
            // 使用二分查找找到第一个大于等于height的位置
            int left = 0, right = size;
            while (left < right) {
                int mid = left + (right - left) / 2;
                if (tails[mid] < height) {
                    left = mid + 1;
                } else {
                    right = mid;
                }
            }
            tails[left] = height;
            if (left == size) {
                size++;
            }
        }
        return size;
    }
    public static void main(String[] args) {
        System.out.println(new MaxEnvelopes().maxEnvelopes(new int[][]{{5, 4}, {6, 4}, {6, 7}, {2, 3}}));
    }
}
