class Solution {
    public int removeDuplicates(int[] nums) {
        int count = 1;
        for (int i = 1; i < nums.length; i+=1) {
            if (nums[i-1] == nums[i]) {
                int n = nums[i-1];
                nums[i-1] = Integer.MAX_VALUE;
                nums[i] = n;
            }
            else {
                count +=1;
            }
        }
        Arrays.sort(nums);
        return count;
    }
}