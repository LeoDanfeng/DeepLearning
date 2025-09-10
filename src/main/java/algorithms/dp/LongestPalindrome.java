package algorithms.dp;

public class LongestPalindrome {
    public String longestPalindrome(String s) {
        // 在下标范围内
        // if dp[i][j] 是回文字符串
        // then dp[i+1][j-1]一定是回文字符串
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        for (int i = 0; i < n; i++) {
            dp[i][i] = true;
        }
        int start = 0;
        int maxLen = 1;
        int len = 2;
        while (len <= n) {
            for (int i = 0; i < n; i++) {
                int j = i + len - 1;
                if (j >= n) {
                    break;
                }
                if (s.charAt(i) == s.charAt(j) && (i + 1 > j - 1 || dp[i + 1][j - 1])) {
                    dp[i][j] = true;
                    if (len > maxLen) {
                        maxLen = len;
                        start = i;
                    }
                }
            }
            len++;
        }
        return s.substring(start, start + maxLen);
    }

    public static void main(String[] args) {
        System.out.println(new LongestPalindrome().longestPalindrome("aaaa"));
        System.out.println(new LongestPalindrome().longestPalindrome("babad"));
        System.out.println(new LongestPalindrome().longestPalindrome("cbbd"));
    }
}
