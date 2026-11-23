class Solution {
    public String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) {
            String res = "";
            int j = 0;
            while (j < strs[i].length() &&
                    j < prefix.length() &&
                    strs[i].charAt(j) == prefix.charAt(j)) {

                res += strs[i].charAt(j);
                j++;
            }
            prefix = res.length() < prefix.length() ? res : prefix;
        }
        return prefix;
    }
}