class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> s = new HashMap<>();
        int[] res = new int[2];

        for (int i = 0; i < numbers.length; i+=1) {
            if (s.containsKey(target-numbers[i])) {
                res[0] = s.get(target-numbers[i]);
                s.put(numbers[i], i+1);
                res[1] = s.get(numbers[i]);
            } else s.put(numbers[i], i+1);
        }
        return res;
    }
}