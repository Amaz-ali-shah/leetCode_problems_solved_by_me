class Solution {
    private int n;
    private boolean[] cols, diag, anti;
    private char[][] board;
    private List<List<String>> res;

    public List<List<String>> solveNQueens(int n) {
        this.n = n;
        cols = new boolean[n];
        diag = new boolean[2 * n - 1];  // index r - c + (n - 1)
        anti = new boolean[2 * n - 1];  // index r + c
        board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        res = new ArrayList<>();
        backtrack(0);
        return res;
    }

    private void backtrack(int r) {
        if (r == n) {
            List<String> sol = new ArrayList<>(n);
            for (char[] row : board) sol.add(new String(row));
            res.add(sol);
            return;
        }
        for (int c = 0; c < n; c++) {
            int d = r - c + n - 1;
            int a = r + c;
            if (cols[c] || diag[d] || anti[a]) continue;

            cols[c] = diag[d] = anti[a] = true;
            board[r][c] = 'Q';
            backtrack(r + 1);
            board[r][c] = '.';
            cols[c] = diag[d] = anti[a] = false;
        }
    }
          }
