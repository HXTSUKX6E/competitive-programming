class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int res = Integer.MAX_VALUE;
        int summ = 0;
        int l = 0;

        for (int r = 0; r < nums.length; r++ ) {

            summ+=nums[r];

            while (summ >= target) { // сужаем окно
                res = Math.min(r-l+1, res);
                summ-=nums[l];
                l++;
            }
        }

        if (res == Integer.MAX_VALUE ) return 0;

        return res;
    }
}