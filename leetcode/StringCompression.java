class Solution {
    public int compress(char[] chars) {
        int count = 1;
        int index = 0;

        if (chars.length == 1) return count;

        for (int i = 0; i < chars.length; i++) {
            if ((i + 1 < chars.length) && chars[i] == chars[i+1]) {
                count+=1;
            } else {
                chars[index] = chars[i]; // ставим index букву
                index++; // прибавляем
                if (count > 1) {
                    String number = String.valueOf(count); // 15 -> "15"

                    for (int j = 0; j < number.length(); j++) {
                        chars[index] = number.charAt(j);
                        index++; // после цирфы если > 1
                    }
                }
                count = 1; // обнулили
            }
        }
        return index;
    }
}