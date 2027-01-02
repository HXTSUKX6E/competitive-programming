class Solution {
    public int minimumDifference(int[] nums, int k) {
        Arrays.sort(nums);
        int l = 0;
        int min = Integer.MAX_VALUE;

        for (int r = k - 1; r < nums.length; r++) {
            min = Math.min(min, nums[r] - nums[l]);
            l++;
        }

        return min;
    }
}