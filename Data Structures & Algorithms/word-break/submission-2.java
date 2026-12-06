class Solution {
    int n;
    Boolean dp[];

    public boolean wordBreak(String s, List<String> wordDict) {
        n = s.length();
        dp = new Boolean[n + 1];

        return func(s, 0, wordDict);
    }

    boolean func(String s, int i, List<String> al) {
        if (i == s.length())
            return dp[i] = true;

        if (dp[i] != null)
            return dp[i];

        // check each word of al
        for (String p : al) {
            int len = p.length();

            if (i + len <= n && s.substring(i, i + len).equals(p)) {
                boolean curr = func(s, i + len, al);

                if (curr)
                    return dp[i] = true;
            }
        }

        return dp[i] = false;
    }
}