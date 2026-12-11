class Solution {
    Integer dp[][];

    public int change(int amount, int[] coins) {
        int n = coins.length;
        dp = new Integer[amount + 1][n + 1];

        return func(amount, coins, n);
    }

    int func(int target, int coins[], int n) {
        if (target == 0)
            return dp[target][n] = 1;
        if (n == 0)
            return dp[target][n] = 0;

        if (dp[target][n] != null)
            return dp[target][n];

        int a1 = 0, a2 = 0;

        // include
        if (target >= coins[n - 1])
            a1 = func(target - coins[n - 1], coins, n);

        // dont include
        a2 = func(target, coins, n - 1);

        return dp[target][n] = a1 + a2;
    }
}
