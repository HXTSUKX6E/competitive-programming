class Solution {
    public int removeElement(int[] nums, int val) {
        int max = Integer.MAX_VALUE;
        int count = 0;

        for (int i = 0; i < nums.length; i+=1) {
            if (nums[i] == val) {
                nums[i] = max;
                count+=1;
            }
            else nums[i - count] = nums[i];
        }

        return nums.length-count;
    }
}