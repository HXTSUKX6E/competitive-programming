class Solution {
    public boolean isValidSudoku(char[][] board) {
        Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] boxes = new HashSet[9];
        int k;

        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }

        for (int i = 0; i < board.length; i+=1) {
            for (int j = 0; j < board[i].length; j+=1) {
                char c = board[i][j];

                if (c == '.') continue;

                k = i / 3 * 3 + (j / 3) ;

                if (rows[i].contains(c)) return false;
                if (cols[j].contains(c)) return false;
                if (boxes[k].contains(c)) return false;

                rows[i].add(c);
                cols[j].add(c);
                boxes[k].add(c);
            }
        }
        return true;
    }
}