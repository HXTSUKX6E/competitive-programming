class Solution {
    public int[] findThePrefixCommonArray(int[] A, int[] B) {
        int count = 0;
        int[] res = new int[A.length];
        Set <Integer> set_A = new HashSet<>();
        Set <Integer> set_B = new HashSet<>();

        for (int i = 0; i < A.length; i++) {

            if (set_A.contains(B[i])) count++;
            else set_B.add(B[i]);

            if (set_B.contains(A[i])) count++;
            else set_A.add(A[i]);

            res[i] = count;
        }

        return res;
    }
}