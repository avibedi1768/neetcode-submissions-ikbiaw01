class Solution {
    public int countSubstrings(String s) {
        int count = 0, n = s.length();

        for (int i = 0; i < n; i++) {
            // odd
            int left = i - 1, right = i + 1;
            count++;

            while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                left--;
                right++;
                count++;
            }

            // even
            if (i + 1 < n && s.charAt(i) == s.charAt(i + 1)) {
                count++;
                left = i - 1;
                right = i + 2;

                while (left >= 0 && right < n && s.charAt(left) == s.charAt(right)) {
                    left--;
                    right++;
                    count++;
                }
            }
        }

        return count;
    }
}
