class Solution {
    public int scoreOfString(String s) {
        int summ = 0;
        for (int i = 0; i < s.length()-1; i++) {
            int c = (int) s.charAt(i);
            int c2 = (int) s.charAt(i+1);
            summ += Math.abs(c-c2);
        }

        return summ;
    }
}