package algorithms.dp;

public class LongestPalindromeSubseq {
    public int longestPalindromeSubseq(String s) {
        // bbbab
        int n = s.length();
        // dp[i][j] [i,j]区间的最大回文子序列长度 其中 j >= i
        // if s.charAt(i) = s.charAt(j)
        // then dp[i][j] = dp[i+1][j-1] + 2
        // if i > j then dp[i][j] = 0
        int[][] dp = new int[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = 1;
        }
        for (int i = 1; i < n; i++) {
            for (int j = i - 1; j >= 0; j--) {
                if (s.charAt(j) == s.charAt(i)) {
                    if (j + 1 > i - 1) {
                        dp[j][i] = 2;
                    } else {
                        dp[j][i] = dp[j + 1][i - 1] + 2;
                    }
                } else {
                    dp[j][i] = Math.max(dp[j + 1][i], dp[j][i - 1]);
                }
            }
        }
        // dp[0][0] = 1
        // dp[1][1] = 1
        // dp[0][1] = 2
        return dp[0][n - 1];
    }

    public static void main(String[] args) {
        LongestPalindromeSubseq lps = new LongestPalindromeSubseq();
        int res = lps.longestPalindromeSubseq("bbbab");
        System.out.println(res);
    }
}
