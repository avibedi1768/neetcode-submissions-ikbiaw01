class Solution {
    Set<String> hs;
    // Boolean dp[];
    Map<String, Boolean> hm;
    boolean flag;

    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        // dp = new Boolean[n + 1];
        hm = new HashMap<>();
        hs = new HashSet<>(wordDict);
        // System.out.println(hs);

        return func(s, 0, "");
    }

    boolean func(String s, int i, String curr) {
        if (i == s.length()) {
            // System.out.println("last -> " + curr);
            flag = hs.contains(curr);
            hm.put(curr + " " + i, flag);
            return flag;
        } else {
            if (hm.containsKey(curr + " " + i))
                return hm.get(curr + " " + i);

            boolean a1 = false, a2 = false;

            curr += s.charAt(i);

            // include space
            if (hs.contains(curr)) {
                // System.out.println("inside -> " + curr);

                if (i == s.length() - 1) {
                    // System.out.println("done bro");
                    flag = true;
                    hm.put(curr + " " + i, flag);
                    return flag;
                }

                a1 = func(s, i + 1, "");
            }

            // System.out.println("after -> " + curr);

            // continue word
            a2 = func(s, i + 1, curr);

            flag = a1 || a2;
            hm.put(curr + " " + i, flag);
            return flag;
        }
    }
}
