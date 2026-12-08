class Solution {
    Integer dp[][];

    public int uniquePaths(int m, int n) {
        dp = new Integer[m][n];

        return func(m - 1, n - 1);
    }

    int func(int m, int n) {
        if (m == 0 || n == 0)
            return dp[m][n] = 1;

        if (dp[m][n] != null)
            return dp[m][n];

        // up
        int a1 = func(m - 1, n);

        // left
        int a2 = func(m, n - 1);

        return dp[m][n] = a1 + a2;
    }
}
