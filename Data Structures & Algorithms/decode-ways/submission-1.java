class Solution {
    int n;
    Integer dp[];

    public int numDecodings(String s) {
        n = s.length();
        dp = new Integer[n + 1];

        return func(s, 0);
    }

    int func(String s, int i) {
        if (i == n)
            return dp[i] = 1;

        if (dp[i] != null)
            return dp[i];

        if (s.charAt(i) == '0')
            return dp[i] = 0;

        int a1 = 0, a2 = 0;

        // include 1
        a1 = func(s, i + 1);

        // include 2
        if (i + 1 < n && Integer.parseInt(s.substring(i, i + 2)) <= 26)
            a2 = func(s, i + 2);

        return dp[i] = a1 + a2;
    }
}
