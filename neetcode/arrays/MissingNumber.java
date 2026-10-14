class Solution {
    public int missingNumber(int[] nums) {
        Set<Integer> s = new HashSet<>();
        int res = 0;

        for (int i = 0; i < nums.length; i += 1) {
            s.add(nums[i]);
        }

        for (int i = 0; i < nums.length+1; i += 1) {
            if (!s.contains(i)) res = i;
        }

        return res;
    }
}