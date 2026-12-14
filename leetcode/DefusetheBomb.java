class Solution {
    public int[] decrypt(int[] code, int k) {
        int summ = 0;
        int[] res = new int[code.length];

        if (k == 0) return res;

        for (int i = 0; i < code.length + Math.abs(k); i++) {
            summ+=code[i % code.length];

            if (i >= Math.abs(k)) { // идем в 1 н-нии

                if (k > 0) {
                    summ -= code[(i - k) % code.length];
                    res[i-k] = summ;
                }
                else {
                    summ -= code[(i + k) % code.length]; // по модулю
                    res[(i + 1) % code.length] = summ; // +1 поскольку меняем некст
                }

            }
        }
        return res;
    }
}