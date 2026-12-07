class Solution {
    boolean[][] row = new boolean[9][10], col = new boolean[9][10], box = new boolean[9][10];

    public void solveSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    int d = board[i][j] - '0';
                    row[i][d] = col[j][d] = box[i / 3 * 3 + j / 3][d] = true;
                }
            }
        }
        solve(board, 0);
    }

    boolean solve(char[][] board, int pos) {
        if (pos == 81) return true;
        int i = pos / 9, j = pos % 9;
        if (board[i][j] != '.') return solve(board, pos + 1);
        int b = i / 3 * 3 + j / 3;
        for (int d = 1; d <= 9; d++) {
            if (row[i][d] || col[j][d] || box[b][d]) continue;
            board[i][j] = (char) ('0' + d);
            row[i][d] = col[j][d] = box[b][d] = true;
            if (solve(board, pos + 1)) return true;
            row[i][d] = col[j][d] = box[b][d] = false;
            board[i][j] = '.';
        }
        return false;
    }
}
