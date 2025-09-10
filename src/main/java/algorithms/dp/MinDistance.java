package algorithms.dp;

public class MinDistance {
    public int minDistance(String word1, String word2) {
        // word1 -> word2 和 word2 -> word1对称
        // 最坏情况Math.max(m, n)
        int m = word1.length();
        int n = word2.length();
        int[][] dp = new int[m + 1][n + 1];

        // 初始化边界条件
        // 当word2为空时，将word1的前i个字符转换为空串需要i次删除操作
        for (int i = 0; i <= m; i++) {
            dp[i][0] = i;
        }

        // 当word1为空时，将空串转换为word2的前j个字符需要j次插入操作
        for (int j = 0; j <= n; j++) {
            dp[0][j] = j;
        }

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                // 如果当前字符相同，不需要额外操作
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    // 取三种操作中的最小值：删除、插入、替换
                    dp[i][j] = Math.min(
                            Math.min(dp[i - 1][j] + 1,     // 删除操作
                                    dp[i][j - 1] + 1),     // 插入操作
                            dp[i - 1][j - 1] + 1         // 替换操作
                    );
                }
            }
        }
        return dp[m][n];
    }

    public static void main(String[] args) {
        MinDistance md = new MinDistance();
        System.out.println(md.minDistance("horse", "ros"));
    }
}
