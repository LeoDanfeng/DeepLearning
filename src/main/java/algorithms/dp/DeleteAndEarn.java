package algorithms.dp;

import java.util.*;

public class DeleteAndEarn {
    public int deleteAndEarn(int[] nums) {
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int num : nums) {
            int orDefault = map.getOrDefault(num, 0);
            map.put(num, orDefault + num);
        }
        int[][] dp = new int[map.size()][];
        int index = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            dp[index++] = new int[]{entry.getKey(), entry.getValue()};
        }
        for (int i = 1; i < dp.length; i++) {
            int last1 = dp[i - 1][0];
            int last1Val = dp[i - 1][1];

            if (dp[i][0] != last1 + 1) {
                dp[i][1] = dp[i][1] + last1Val;
                continue;
            }
            // last1 + 1 == dp[i][0]
            int last2 = i >= 2 ? dp[i - 2][0] : 0;
            int last2Val = i >= 2 ? dp[i - 2][1] : 0;
            dp[i][1] = Math.max(last1Val, last2Val + dp[i][1]);
        }
        return dp[dp.length - 1][1];
    }

    public int deleteAndEarn1(int[] nums) {
        int max = nums[0];
        for (int i = 0; i < nums.length; i++) {
            max = Math.max(max, nums[i]);
        }
        int[] count = new int[max + 1];
        for (int i = 0; i < nums.length; i++) {
            count[nums[i]] = count[nums[i]] + 1;
        }
        int[] dp = new int[max + 1];
        dp[0] = 0;
        dp[1] = count[1];
        for (int i = 2; i <= max; i++) {
            dp[i] = Math.max(dp[i - 1], dp[i - 2] + i * count[i]);
        }
        return dp[max];
    }

    public static void main(String[] args) {
        DeleteAndEarn deleteAndEarn = new DeleteAndEarn();
        int[] nums = {3, 4, 2, 11, 11, 4, 3, 4, 6, 3};
        System.out.println(deleteAndEarn.deleteAndEarn(nums));
        System.out.println(deleteAndEarn.deleteAndEarn1(nums));
    }
}
