package algorithms.dp;

public class MaxProfit {

    public int official(int[] prices) {
        int buy1 = -prices[0];
        int sell1 = 0;
        int buy2 = -prices[0];
        int sell2 = 0;

        for (int i = 1; i < prices.length; i++) {
            buy1 = Math.max(buy1, -prices[i]);
            sell1 = Math.max(sell1, prices[i] + buy1);
            buy2 = Math.max(buy2, sell1 - prices[i]);
            sell2 = Math.max(sell2, prices[i] + buy2);
        }
        return sell2;
    }

    public int maxProfit(int[] prices) {
        // prices = [3,3,5,0,0,3,1,4]
        int n = prices.length;
        int[] dp = new int[n];
        int[] forwards = maxProfitOfRangeStartWith0(prices);
        int[] backwards = maxProfitOfRangeBackwards(prices);
        for (int i = 0; i < n; i++) {
            dp[i] = forwards[i] + backwards[i];
        }
        int max = 0;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, dp[i]);
        }
        return max;
    }

    private int[] maxProfitOfRangeStartWith0(int[] prices) {
        // prices = [3,3,5,0,0,3,1,4]
        // dp = [0,0,2,0,0,3,3,4] // 开始为i，结束为k
        int n = prices.length;
        int[] dp = new int[n];
        dp[0] = 0;
        int start = 0;
        int maxPrice = prices[start];
        for (int k = start + 1; k <= n - 1; k++) {
            if (prices[k] >= prices[start]) {
                dp[k] = dp[k - 1] + Math.max((prices[k] - maxPrice), 0);
                if (prices[k] > maxPrice) maxPrice = prices[k];
            } else {
                dp[k] = 0;
                start = k;
                maxPrice = prices[start];
            }
        }
        for (int k = 1; k < dp.length; k++) {
            dp[k] = Math.max(dp[k], dp[k - 1]);
        }
        return dp;
    }

    private int[] maxProfitOfRangeBackwards(int[] prices) {
        int n = prices.length;
        int[] dp = new int[n];
        dp[n - 1] = 0;
        int start = n - 1;
        int minPrice = prices[start];
        for (int k = start - 1; k >= 0; k--) {
            if (prices[k] <= prices[start]) {
                dp[k] = dp[k + 1] + Math.max((minPrice - prices[k]), 0);
                if (minPrice > prices[k]) minPrice = prices[k];
            } else {
                dp[k] = 0;
                start = k;
                minPrice = prices[start];
            }
        }
        for (int k = n - 2; k >= 0; k--) {
            dp[k] = Math.max(dp[k], dp[k + 1]);
        }
        return dp;
    }

    public static void main(String[] args) {
        int[] prices = {3, 3, 5, 0, 0, 3, 1, 4};
        System.out.println(new MaxProfit().maxProfit(prices));
    }
}
