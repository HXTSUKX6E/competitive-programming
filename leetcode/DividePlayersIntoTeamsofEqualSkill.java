class Solution {
    public long dividePlayers(int[] skill) {
        int summ = 0;
        int k = 0;
        long res = 0;

        for (int i = 0; i < skill.length; i++) {
            summ += skill[i];
        }

        if (summ % (skill.length / 2) == 0) k = summ / (skill.length / 2);
        else return -1;

        int left = 0;
        int right = skill.length - 1;

        Arrays.sort(skill);

        for (int i = 0; i < skill.length / 2; i++) {
            if (skill[left] + skill[right] != k) return -1;
            res += skill[left] * skill[right];
            left++;
            right--;
        }

        return res;
    }
}