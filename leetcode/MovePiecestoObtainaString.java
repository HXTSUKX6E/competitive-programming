class Solution {
    public boolean canChange(String start, String target) {

        int l = 0;
        int r = 0;

        while (l < start.length() || r < start.length()) {
            while (l < start.length() && start.charAt(l) == '_') l++;
            while (r < target.length() && target.charAt(r) == '_') r++;

            if (l == start.length() || r == start.length()) {
                if (l == r && l == start.length()) return true;
                else return false;
            }

            if (start.charAt(l) != target.charAt(r)) return false;
            if (start.charAt(l) == 'R' && l > r) return false;
            if (start.charAt(l) == 'L' && l < r) return false;

            l++;
            r++;
        }

        return true;
    }
}