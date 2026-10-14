class Solution {
    public int findMin(int[] nums) {
        int l = 0;
        int r = nums.length-1;

        while (l < r) {
            int mid = (l + r - 1) / 2; // середина сдвинутого
            if (nums[mid] > nums[r]) l = mid + 1; // идея сравнения правого, а не левого)))) ведь справа всегда < будет
            else r = mid;
        }
        return nums[l];
    }
}