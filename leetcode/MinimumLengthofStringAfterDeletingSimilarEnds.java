class Solution {
    public int minimumLength(String s) {
        int count = s.length();
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            if (s.charAt(l) == s.charAt(r)) {
                Character current = s.charAt(l); // сохраняем для 2-вайлов, 0(n)
                while (l <= r && s.charAt(l) == current){ //важен порядок для индекс оф баундс
                    l++;
                }
                while (l <= r && s.charAt(r) == current) {
                    r--;
                }
            } else return r - l + 1;
        }

        return r - l + 1;
    }
}