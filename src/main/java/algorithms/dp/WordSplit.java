package algorithms.dp;

import java.util.*;

public class WordSplit {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> memo = new HashSet<>(wordDict);
        memo.add("");
        int n = s.length();
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= i; j++) {
                String x1 = s.substring(0, j);
                String x2 = s.substring(j, i);
                if (memo.contains(x1) && memo.contains(x2)) {
                    memo.add(s.substring(0, i));
                    break;
                }
            }
        }
        return memo.contains(s);
    }

    public boolean wordBreak1(String s, List<String> wordDict) {
        // 将字典转换为HashSet以提高查找效率
        Set<String> wordSet = new HashSet<>(wordDict);

        // dp[i] 表示字符串 s 的前 i 个字符是否可以被字典中的单词分割
        boolean[] dp = new boolean[s.length() + 1];

        // 初始状态：空字符串可以被分割
        dp[0] = true;

        // 填充DP数组
        for (int i = 1; i <= s.length(); i++) {
            // 对于每个位置i，检查所有可能的分割点j
            for (int j = 0; j < i; j++) {
                // 如果前j个字符可以被分割，且从j到i的子串在字典中
                if (dp[j] && wordSet.contains(s.substring(j, i))) {
                    // 则前i个字符也可以被分割
                    dp[i] = true;
                    // 找到一个可行解即可跳出内层循环
                    break;
                }
            }
        }

        // 返回整个字符串是否可以被分割
        return dp[s.length()];
    }

    public boolean wordBreak2(String s, List<String> wordDict) {
        int n = s.length();
        boolean[] dp = new boolean[n];
        for (int i = 0; i < n; i++) {
            if (wordDict.contains(s.substring(0, i + 1))) {
                dp[i] = true;
                continue;
            }
            for (int j = 0; j < i; j++) {
                if (dp[j] && wordDict.contains(s.substring(j + 1, i + 1))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[n - 1];
    }

    public static void main(String[] args) {
        WordSplit solution = new WordSplit();
        System.out.println(solution.wordBreak2("leetcode", Arrays.asList("leet", "code")));
    }
}
