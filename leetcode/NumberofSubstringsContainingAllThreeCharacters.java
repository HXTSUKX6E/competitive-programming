class Solution {
    public int numberOfSubstrings(String s) {
        int l = 0;
        int count = 0;
        Map <Character, Integer> map = new HashMap<>();

        for (int r = 0; r < s.length(); r++) {
            map.put(s.charAt(r), map.getOrDefault(s.charAt(r), 0) + 1);

            while (map.size() == 3) {
                count += s.length() - r; // кол-во (abc = 1)

                char left = s.charAt(l);
                map.put(left, map.get(left) - 1); // -1 при повторе

                if (map.get(left) == 0) { // пустой - удаляем
                    map.remove(left);
                }

                l++;
            }
        }

        return count;
    }
}