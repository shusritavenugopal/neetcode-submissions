class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean[][] rows = new boolean[9][9];
        boolean[][] cols = new boolean[9][9];
        boolean[][] boxs = new boolean[9][9];

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                char current = board[i][j];
                if (current == '.') continue;

                int num = current - '1';
                int b = (i / 3) * 3 + (j / 3);

                if (rows[i][num] || cols[j][num] || boxs[b][num]) {
                    return false;
                }

                rows[i][num] = true;
                cols[j][num] = true;
                boxs[b][num] = true;
            }
        }
        return true;
    }
}
