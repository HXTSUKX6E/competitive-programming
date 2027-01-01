class Solution {
    public int minimumRecolors(String blocks, int k) {
        int min_count = k;
        int count = 0;
        for (int i = 0; i < blocks.length(); i++) {

            Character ch = blocks.charAt(i);
            if (ch == 'W') {
                count++;
            }

            if (i >= k && blocks.charAt(i-k) == 'W') {
                count--;
            }

            if (i >= k-1) {
                min_count = Math.min(min_count, count);
            }
        }
        return min_count;
    }
}