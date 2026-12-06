class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        String[] s1 = sentence1.split(" "); // массивы строк
        String[] s2 = sentence2.split(" ");
        int l = 0;
        int r = 0;

        int min = Math.min(s1.length, s2.length);

        while (l < min && s1[l].equals(s2[l])) {
            l++;
        }

        while (l+r < min && s1[s1.length - 1 - r].equals(s2[s2.length - 1 - r])) { // l + r Для неучитывания повторов
            r++;
        }

        return l + r == min;
    }
}