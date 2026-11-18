class Solution {
    public void gameOfLife(int[][] board) {
        int rows = board.length;
        int cols = board[0].length;

        int[][] matrix = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {

                int count = 0;

                for (int di = -1; di <= 1; di++) {
                    for (int dj = -1; dj <= 1; dj++) {
                        if (di == 0 && dj == 0) {
                            continue;
                        }

                        int row = i + di;
                        int col = j + dj;
                        if (row >= 0 && row < rows &&
                                col >= 0 && col < cols) {
                            count += board[row][col];
                        }
                    }
                }

                if (count == 3 || (board[i][j] == 1 && count == 2)) {
                    matrix[i][j] = 1;
                }
            }
        }

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                board[i][j] = matrix[i][j];
            }
        }
    }
}