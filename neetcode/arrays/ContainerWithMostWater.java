class Solution {
    public int maxArea(int[] height) {
        int left = 0; //l
        int right = height.length - 1; //r
        int max = 0;
        int left_value, right_value;

        for (int i = 0; i < height.length; i+=1) {
            left_value = height[left];
            right_value = height[right];

            max = Math.max(max, Math.min(left_value, right_value) * (right - left));
            if (right_value < left_value) right-=1;
            else left+=1;
        }
        return max;
    }
}