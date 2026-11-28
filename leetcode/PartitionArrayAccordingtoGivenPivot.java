class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        Queue<Integer> queue_right = new ArrayDeque<>();
        Queue<Integer> queue_left = new ArrayDeque<>();

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < pivot) {
                queue_left.offer(nums[i]);
            } else if (nums[i] > pivot) {
                queue_right.offer(nums[i]);
            }
        }

        int leftSize = queue_left.size();
        int rightStart = nums.length - queue_right.size();

        for (int i = 0; i < leftSize; i++) {
            nums[i] = queue_left.poll();
        }

        for (int i = leftSize; i < nums.length; i++) {
            if (i < rightStart) {
                nums[i] = pivot;
            } else {
                nums[i] = queue_right.poll();
            }
        }

        return nums;
    }
}