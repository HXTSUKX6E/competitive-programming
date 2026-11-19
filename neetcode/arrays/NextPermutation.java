class Solution {
    public void nextPermutation(int[] nums) {
        int l = 0;
        int r = nums.length-1;
        int index = nums.length-1;

        for (int i = nums.length-1; i > 0; i-=1) {
            if (nums[i] > nums[i-1]) { //ищем перепад

                while (nums[index] <= nums[i - 1]) { // ищем следующий по возрастанию в отсортированном хвосте
                    index--;
                }
                // меняем
                int pr = nums[i-1];
                nums[i-1] = nums[index];
                nums[index] = pr;
                l = i;
                break;
            }
        }

        // разворот хвоста
        while (l < r) {
            int k = nums[r];
            nums[r] = nums[l];
            nums[l] = k;
            l++;
            r--;
        }
    }
}