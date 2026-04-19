class Solution {
    public boolean isPalindrome(String s) {
        String s_cleaned = s.replaceAll("[^\\p{L}\\p{N}]", "").toLowerCase() ;
        char[] arr = s_cleaned.toCharArray();
        for (int i = 0; i < arr.length / 2; i+=1) {
            if (arr[i] == arr[arr.length-i-1]) continue;
            else return false;
        }
        return true;
    }
}