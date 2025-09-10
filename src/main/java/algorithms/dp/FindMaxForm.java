package algorithms.dp;

public class FindMaxForm {
    public int findMaxForm(String[] strs, int m, int n) {
        // dp[i][j]表示使用i个0和j个1能组成的最大字符串数量
        int[][] dp = new int[m + 1][n + 1];
        // 遍历每个字符串
        for (String str : strs) {
            // 计算当前字符串中0和1的数量
            int[] zeroOne = getZeroOne(str);
            int zeros = zeroOne[0];
            int ones = zeroOne[1];
            // 从后向前遍历，避免重复使用同一个字符串
            for (int i = m; i >= zeros; i--) {
                for (int j = n; j >= ones; j--) {
                    // 状态转移：选或不选当前字符串
                    dp[i][j] = Math.max(dp[i][j], dp[i - zeros][j - ones] + 1);
                }
            }
        }
        return dp[m][n];
    }

    public int[] getZeroOne(String str) {
        int[] res = new int[2];
        for (char c : str.toCharArray()) {
            if (c == '0') {
                res[0]++;
            } else {
                res[1]++;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        FindMaxForm findMaxForm = new FindMaxForm();
        int res = findMaxForm.findMaxForm(new String[]{"0", "1101", "01", "00111", "1", "10010", "0", "0", "00", "1", "11", "0011"}, 63, 36);
        System.out.println(res);
    }
}
