class Solution {
    public String longestPalindrome(String s) {
        String ans = "";
        int n = s.length();

        for (int i = 0; i < n; i++) {
            // odd
            String curr = s.charAt(i) + "";

            if (ans.length() < curr.length())
                ans = curr;

            int left = i - 1, right = i + 1;

            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                curr = s.charAt(left) + curr + s.charAt(right);

                if (ans.length() < curr.length())
                    ans = curr;

                left--;
                right++;
            }

            // even
            if (i + 1 < n && s.charAt(i) == s.charAt(i + 1)) {
                curr = s.charAt(i) + "" + s.charAt(i + 1);

                if (ans.length() < curr.length())
                    ans = curr;

                left = i - 1;
                right = i + 2;

                while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                    curr = s.charAt(left) + curr + s.charAt(right);

                    if (ans.length() < curr.length())
                        ans = curr;

                    left--;
                    right++;
                }
            }
        }

        return ans;
    }
}
