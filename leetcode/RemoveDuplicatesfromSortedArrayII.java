class Solution {
    public int removeDuplicates(int[] nums) {
        int index = 0;
        int count = 1;

        for (int i = 0; i < nums.length; i++) {
            if (i + 1 < nums.length && nums[i] == nums[i + 1]) {
                count++;
            } else {
                nums[index] = nums[i];
                index++;

                if (count >= 2) {
                    nums[index] = nums[i];
                    index++;
                }

                count = 1;
            }
        }

        return index;
    }
}