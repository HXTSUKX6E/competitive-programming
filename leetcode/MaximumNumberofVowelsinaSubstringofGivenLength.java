class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        int res = 0;
        Set<Character> set = Set.of('a', 'e', 'i', 'o', 'u');

        for (int i = 0; i < s.length(); i++) {
            if (set.contains(s.charAt(i))) {
                count++;
            }

            if (i >= k && set.contains(s.charAt(i - k))) { // не ловим iob
                count--;
            }

            res = Math.max(count, res);
        }

        return res;
    }
}