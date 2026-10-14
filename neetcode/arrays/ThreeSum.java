class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);

        int n = nums.length;
        int l = 0;
        int r = 0;

        for (int i = 0; i < nums.length; i+=1) {
            if (nums[i] > 0) break;
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            l = i + 1;
            r = n - 1;
            while (l < r) {
                int summ = nums[i] + nums[l] + nums[r];
                if (summ == 0) {
                    result.add(Arrays.asList(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) l++;
                    while (l < r && nums[r] == nums[r + 1]) r--;
                }
                else if (summ < 0) {
                    l+=1;
                }
                else r-=1;
            }
        }
        return result;
    }
}