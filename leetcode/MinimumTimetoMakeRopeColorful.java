// можно обычным фором
class Solution {
    public int minCost(String colors, int[] neededTime) {
        int r = 0;
        int l = 0;
        int res = 0;

        if (colors.length() == 1) return 0;

        while (r < colors.length()) {
            int summ = 0;
            int max = 0;

            while (r < colors.length() && colors.charAt(l) == colors.charAt(r)) {
                summ+= neededTime[r];
                max = Math.max(max, neededTime[r]);
                r++;

            }
            res += summ - max;
            l = r;
        }
        return res;
    }
}