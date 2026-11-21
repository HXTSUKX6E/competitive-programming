class Solution {
    public int appendCharacters(String s, String t) {
        int j = 0; // указатель for t

        for (int i = 0; i < s.length(); i++) {
            if (t.charAt(j) == s.charAt(i) && j < t.length()) {
                j++;
            }
            if (j == t.length()) return 0;
        }
        return t.length() - j;
    }
}