class Solution {
    public boolean isAnagram(String s, String t) {
        Character s_ch, n_ch;
        Map<Character, Integer> map1 = new HashMap<>();
        Map<Character, Integer> map2 = new HashMap<>();

        if (s.length() != t.length()) return false;

        for (int i = 0; i < s.length(); i+=1) {
            s_ch = s.charAt(i);
            n_ch = t.charAt(i);

            if (map1.containsKey(s_ch)) map1.put(s_ch, map1.get(s_ch)+1);
            else map1.put(s_ch, 1);

            if (map2.containsKey(n_ch)) map2.put(n_ch, map2.get(n_ch)+1);
            else map2.put(n_ch, 1);
        }
        if (map1.equals(map2)) return true;
        else return false;
    }
}