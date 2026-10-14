class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int count = 0;
        int max = 0;

        for (int i = 0 ; i < nums.length; i+=1) {
            set.add(nums[i]);
        }

        for (int num : set) { //итерация по сету важно)
            if (!set.contains(num - 1)) {
                int n = num;
                count = 1;
                while (set.contains(n+1)) {
                    count+=1;
                    n+=1;
                }
                max = Math.max(max, count);
            }
        }

        return max;
    }
}