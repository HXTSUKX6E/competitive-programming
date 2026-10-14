class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        if (n > s2.length()) return false;

        Map<Character, Integer> need = new HashMap<>();
        Map<Character, Integer> window = new HashMap<>();

        for (int i = 0; i < n; i++) {
            char a = s1.charAt(i);
            need.put(a, need.getOrDefault(a, 0) + 1);

            char b = s2.charAt(i);
            window.put(b, window.getOrDefault(b, 0) + 1);
        }
        if (need.equals(window)) return true;

        for (int i = n; i < s2.length(); i++) {
            // буква вошла справа
            char in = s2.charAt(i);
            window.put(in, window.getOrDefault(in, 0) + 1);

            // буква вышла слева
            char out = s2.charAt(i - n);
            window.put(out, window.get(out) - 1);
            if (window.get(out) == 0) window.remove(out);

            if (need.equals(window)) return true;
        }
        return false;
    }
}