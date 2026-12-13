class Solution {
    private boolean[][] rows = new boolean[9][9];
    private boolean[][] cols = new boolean[9][9];
    private boolean[][] boxes = new boolean[9][9];

    public void solveSudoku(char[][] board) {
        // Initialize the constraint arrays with existing numbers
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] != '.') {
                    int num = board[r][c] - '1';
                    rows[r][num] = true;
                    cols[c][num] = true;
                    boxes[(r / 3) * 3 + (c / 3)][num] = true;
                }
            }
        }
        backtrack(board);
    }

    private boolean backtrack(char[][] board) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (board[r][c] == '.') {
                    int boxIdx = (r / 3) * 3 + (c / 3);
                    for (int d = 0; d < 9; d++) {
                        if (rows[r][d] || cols[c][d] || boxes[boxIdx][d]) continue;

                        // Place digit
                        board[r][c] = (char) ('1' + d);
                        rows[r][d] = cols[c][d] = boxes[boxIdx][d] = true;

                        if (backtrack(board)) return true;

                        // Undo
                        board[r][c] = '.';
                        rows[r][d] = cols[c][d] = boxes[boxIdx][d] = false;
                    }
                    return false; // No digit fits — trigger backtrack
                }
            }
        }
        return true; // All cells filled
    }
                 }
