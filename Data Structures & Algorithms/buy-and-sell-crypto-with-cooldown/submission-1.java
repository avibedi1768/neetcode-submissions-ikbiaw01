class Solution {
    Integer dp[][];

    // 0 -> buy, 1 -> sell
    public int maxProfit(int[] prices) {
        int n = prices.length;

        dp = new Integer[n + 2][2];

        return func(prices, 0, 0);
    }

    int func(int prices[], int i, int flag) {
        if (i >= prices.length)
            return dp[i][flag] = 0;

        if (dp[i][flag] != null)
            return dp[i][flag];

        int a1 = 0, a2 = 0;
        if (flag == 0) {
            // buy
            a1 = -prices[i] + func(prices, i + 1, 1);

            // dont buy yet
            a2 = 0 + func(prices, i + 1, 0);
        } else {
            // sell
            a1 = prices[i] + func(prices, i + 2, 0);

            // dont sell yet
            a2 = 0 + func(prices, i + 1, 1);
        }

        return dp[i][flag] = Math.max(a1, a2);
    }
}
