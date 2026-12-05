class Solution {
    public int[] rearrangeArray(int[] nums) {
        Deque<Integer> queue_plus = new ArrayDeque<>();
        Deque<Integer> queue_minus = new ArrayDeque<>();

        for (int i = 0; i<nums.length; i++) {
            if (nums[i] > 0) queue_plus.offer(nums[i]);
            else queue_minus.offer(nums[i]);
        }

        for (int i = 0; i<nums.length; i++) {
            if (i % 2 == 0) nums[i] = queue_plus.poll();
            else nums[i] = queue_minus.poll();
        }

        return nums;
    }
}