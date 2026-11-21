class Solution {
    public int lengthOfLastWord(String s) {
        int i = s.length()-1;
        int res = 0;

        while (s.charAt(i) == ' ' && i >= 0) i--;

        while (i>=0) {
            if (s.charAt(i) != ' ') res++;
            else break;
            i--;
        }

        return res;
    }
}