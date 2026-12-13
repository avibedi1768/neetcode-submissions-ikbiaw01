class Solution {
    List<List<String>> ans;

    public List<List<String>> partition(String s) {
        ans = new ArrayList<>();

        func(s, 0, 0, new ArrayList<>());
        return ans;
    }

    void func(String s, int beg, int end, List<String> al) {
        if (beg == s.length()) {
            ans.add(new ArrayList<>(al));
        } else {
            if (palin(s, beg, end)) {
                al.add(s.substring(beg, end + 1));
                func(s, end + 1, end + 1, al);
                al.remove(al.size() - 1);
            }

            if (end + 1 < s.length())
                func(s, beg, end + 1, al);
        }
    }

    boolean palin(String s, int i, int j) {
        while (i <= j)
            if (i <= j && s.charAt(i++) != s.charAt(j--))
                return false;

        return true;
    }
}
