class Solution {
    public boolean isSubsequence(String s, String t) {
        int i = 0; // указатель for s

        int n = s.length();
        int l = t.length();

        if (n > l) return false;
        if (n == 0) return true;

        for (int j = 0; j < l; j++) {
            if (i == n) return true;
            if (s.charAt(i) == t.charAt(j)) i++;
        }

        if (i == n) return true;
        else return false;
    }
}