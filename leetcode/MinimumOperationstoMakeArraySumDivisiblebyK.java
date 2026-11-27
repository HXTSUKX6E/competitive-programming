class Solution {
    public int minOperations(int[] nums, int k) {
        int summ = 0;
        int count = 0;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            summ+=nums[i];
        }

        while (summ % k != 0) {
            summ--;
            count++;
        }

        return count;
    }
}