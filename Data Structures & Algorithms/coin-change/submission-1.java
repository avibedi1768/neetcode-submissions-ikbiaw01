class Solution {
    int n;
    Integer dp[][];

    public int coinChange(int[] coins, int amount) {
        n = coins.length;
        dp = new Integer[n + 1][amount + 1];

        int a = func(coins, amount, n);

        return a >= Integer.MAX_VALUE / 2 ? -1 : a;
    }

    int func(int coins[], int target, int n) {
        if (target == 0)
            return dp[n][target] = 0;

        if (n == 0)
            return dp[n][target] = Integer.MAX_VALUE / 2;

        if (dp[n][target] != null)
            return dp[n][target];

        int a1 = Integer.MAX_VALUE / 2, a2 = a1;

        // include
        if (target >= coins[n - 1])
            a1 = 1 + func(coins, target - coins[n - 1], n);

        // dont include
        a2 = func(coins, target, n - 1);

        return dp[n][target] = Math.min(a1, a2);
    }
}
