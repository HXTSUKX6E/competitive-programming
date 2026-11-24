class Solution {
    public String addSpaces(String s, int[] spaces) {
        StringBuilder res = new StringBuilder();
        int pos = 0;
        for (int i = 0; i < spaces.length; i++) {
            int index = spaces[i];
            res.append(s.substring(pos, index) + " ");
            pos = index;
        }

        res.append(s.substring(pos));

        return res.toString();
    }
}