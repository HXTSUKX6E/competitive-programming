class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();
        Set<Integer> s_res = new HashSet<>();
        int j = 0;

        for (int i = 0; i < nums1.length; i+=1) {
            s1.add(nums1[i]);
        }

        for (int i = 0; i < nums2.length; i+=1) {
            s2.add(nums2[i]);
        }

        for (int el : s1) {
            if (s2.contains(el)) s_res.add(el);
        }

        int nums[] = new int[s_res.size()];

        for (int el: s_res) {
            nums[j] = el;
            j+=1;
        }

        return nums;
    }
}