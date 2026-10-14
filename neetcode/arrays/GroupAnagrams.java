class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (int i=0; i<strs.length; i+=1) {
            char[] chr = strs[i].toCharArray();
            Arrays.sort(chr);
            String str = new String(chr);

            if (!map.containsKey(str)) map.put(str, new ArrayList<>());
            map.get(str).add(strs[i]);
        }
        return new ArrayList<>(map.values());
    }
}