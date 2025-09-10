package algorithms.dp;

public class SquareCount {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            dp[i] = i; // 最坏情况，每个数都由1组成
            for (int j = 1; j * j <= i; j++) {
                // 尝试减去每一个可能的完全平方数
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }

        return dp[n];
    }

    public static void main(String[] args) {

    }
}
