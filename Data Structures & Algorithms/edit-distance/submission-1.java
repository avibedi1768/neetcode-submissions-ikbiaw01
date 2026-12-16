class Solution {
    Integer dp[][];

    public int minDistance(String word1, String word2) {
        int n1 = word1.length(), n2 = word2.length();

        dp = new Integer[n1 + 1][n2 + 1];

        return func(word1, n1, word2, n2);
    }

    int func(String s1, int n1, String s2, int n2) {
        if (n1 == 0)
            return dp[n1][n2] = n2;

        if (n2 == 0)
            return dp[n1][n2] = n1;

        if (dp[n1][n2] != null)
            return dp[n1][n2];

        if (s1.charAt(n1 - 1) == s2.charAt(n2 - 1))
            return dp[n1][n2] = func(s1, n1 - 1, s2, n2 - 1);

        int a1 = Integer.MAX_VALUE / 2, a2 = Integer.MAX_VALUE / 2, a3 = Integer.MAX_VALUE / 2;

        a1 = 1 + func(s1, n1, s2, n2 - 1);

        a2 = 1 + func(s1, n1 - 1, s2, n2);

        a3 = 1 + func(s1, n1 - 1, s2, n2 - 1);

        return dp[n1][n2] = Math.min(a1, Math.min(a2, a3));
    }
}
