class Solution {
    public void moveZeroes(int[] nums) {
        int count = 0;
        int n_count = 0;

        for (int i = 0; i < nums.length; i+=1) {
            if (nums[i] == 0) count+=1;
        }

        for (int i = 0; i < nums.length; i+=1) {
            if (nums[i] != 0) {
                nums[n_count] = nums[i];
                n_count+=1;
            }
        }

        for (int i = n_count; i < nums.length; i+=1) {
            nums[i] = 0;
        }

    }
}