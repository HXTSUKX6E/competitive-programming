class Solution {
    public int bagOfTokensScore(int[] tokens, int power) {
        int r = tokens.length-1;
        int l = 0;
        int count = 0;
        int count_max = 0;

        Arrays.sort(tokens);

        while (l <= r) {

            if (power < tokens[l]) {
                if (count == 0) return count;
                else {
                    count--;
                    power+=tokens[r];
                    r--;
                }
            }
            else {
                power-=tokens[l];
                count++;
                l++;
            }
            count_max = Math.max(count, count_max);
        }

        return count_max;
    }
}