class Solution {
    public int search(int[] nums, int target) {
        // indexes
        int l = 0;
        int r = nums.length - 1;
        // идея - сравнить половинки
        while (l <= r) {
            int mid = l +  (r - l) / 2;

            if (nums[mid] == target) return mid;

            if (nums[l] <= nums[mid]) {
                // левая половина [l..mid] отсортирована
                if (nums[l] <= target && target < nums[mid]) r = mid - 1;
                else l = mid + 1;
            } else {
                // правая половина [mid..r] отсортирована
                if (nums[mid] < target && target <= nums[r]) l = mid + 1;
                else r = mid - 1;
            }
        }
        return -1;
    }
}