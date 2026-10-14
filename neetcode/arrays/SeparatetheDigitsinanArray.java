class Solution {
    public int[] separateDigits(int[] nums) {
        List<Integer> lis = new ArrayList<>();
        int num;

        for (int i = 0; i< nums.length; i+=1) {
            num = nums[i];
            List<Integer> lis2 = new ArrayList<>();

            while (num > 0) {
                lis2.add(num % 10);
                num = num / 10;
            }

            for (int j = lis2.size()-1; j>=0; j-=1) {
                lis.add(lis2.get(j));
            }

        }

        int res_nums[] = new int[lis.size()];

        for (int i = 0; i < lis.size(); i+=1) {
            res_nums[i] = lis.get(i);
        }

        return res_nums;
    }
}