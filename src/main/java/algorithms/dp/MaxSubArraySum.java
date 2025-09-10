package algorithms.dp;

public class MaxSubArraySum {
    public int maxSubArraySum(int[] a) {
        int n = a.length;
        int[] dp = new int[n];
        // dp[n] 代表以下标n结尾的最大子数组之和
        dp[0] = a[0];
        int maxSum = a[0];
        for (int i = 1; i < n; i++) {
            if (dp[i - 1] < 0) dp[i] = a[i];
            else dp[i] = dp[i - 1] + a[i];
            maxSum = Math.max(maxSum, dp[i]);
        }
        return maxSum;
    }

    public static void main(String[] args) {
        int[] a = {-2, -3, 4, -1, -2, 1, 5, -3};
        System.out.println(new MaxSubArraySum().maxSubArraySum(a));
    }
}
