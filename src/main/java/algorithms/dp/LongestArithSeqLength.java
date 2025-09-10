package algorithms.dp;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class LongestArithSeqLength {
    public int longestArithSeqLength(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        // dp[i][d] 表示以 nums[i] 结尾，公差为 d 的最长等差数列长度
        Map<Integer, Integer>[] dp = new HashMap[n];
        int maxLength = 2;

        for (int i = 0; i < n; i++) {
            dp[i] = new HashMap<>();
            for (int j = 0; j < i; j++) {
                int diff = nums[i] - nums[j];
                // dp[j].getOrDefault(diff, 1) 获取以 j 结尾公差为 diff 的最长等差数列长度
                // 如果不存在，则默认为 1（只有 nums[j]）
                int length = dp[j].getOrDefault(diff, 1) + 1;
                dp[i].put(diff, length);
                maxLength = Math.max(maxLength, length);
            }
        }

        return maxLength;
    }

    public int officialLongestArithSeqLength(int[] nums) {
        int minv = Arrays.stream(nums).min().getAsInt();
        int maxv = Arrays.stream(nums).max().getAsInt();
        int diff = maxv - minv;
        int ans = 1;
        for (int d = -diff; d <= diff; ++d) {
            int[] f = new int[maxv + 1];
            Arrays.fill(f, -1);
            for (int num : nums) {
                int prev = num - d;
                if (prev >= minv && prev <= maxv && f[prev] != -1) {
                    f[num] = Math.max(f[num], f[prev] + 1);
                    ans = Math.max(ans, f[num]);
                }
                f[num] = Math.max(f[num], 1);
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {3, 6, 9, 12};
        System.out.println(new LongestArithSeqLength().longestArithSeqLength(nums));

        nums = new int[]{20, 1, 15, 3, 10, 5, 8};
        System.out.println(new LongestArithSeqLength().longestArithSeqLength(nums));

        nums = new int[]{9,4,7,2,10};
        System.out.println(new LongestArithSeqLength().longestArithSeqLength(nums));
    }
}
