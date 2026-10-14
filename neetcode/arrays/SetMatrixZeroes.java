class Solution {
    public void setZeroes(int[][] matrix) {
        Set<Integer> s1 = new HashSet<>();
        Set<Integer> s2 = new HashSet<>();

        for (int i = 0; i < matrix.length; i+=1) {
            for (int j = 0; j < matrix[i].length; j+=1) {
                if (matrix[i][j] == 0) {
                    s1.add(i);
                    s2.add(j);
                }
            }
        }

        for (int i = 0; i < matrix.length; i+=1) {
            for (int j = 0; j < matrix[i].length; j+=1) {
                if (s1.contains(i) || s2.contains(j)) matrix[i][j] = 0;
            }
        }
    }
}