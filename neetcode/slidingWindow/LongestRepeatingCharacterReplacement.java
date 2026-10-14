class Solution {
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> count = new HashMap<>();
        int l = 0;
        int maxCount = 0;
        int best = 0;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            count.put(c, count.getOrDefault(c, 0) + 1);
            maxCount = Math.max(maxCount, count.get(c)); // максим. всречающаяся

            // чужих букв больше k — сдвигаем левый край
            if ((i - l + 1) - maxCount > k) {
                char left = s.charAt(l);
                count.put(left, count.get(left) - 1);
                l++;
            }

            best = Math.max(best, i - l + 1);
        }
        return best;
    }
}