class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int l = 0;
        int r = matrix.length * matrix[0].length;
        int n = matrix[0].length;

        // mid/n = какая столбец
        // mid%n = какая строка
        while (l < r) {
            int mid = (l + r) / 2 ;
            if (matrix[mid / n][mid % n] == target) return true;
            if (matrix[mid / n][mid % n] > target) r = mid;
            else l = mid+1;
        }
        return false;
    }
}