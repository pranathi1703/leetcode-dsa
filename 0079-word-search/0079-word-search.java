class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (dfs(board, word, r, c, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int i) {
        int rows = board.length;
        int cols = board[0].length;

        if (r < 0 || r == rows || c < 0 || c == cols) {
            return false;
        }
        if (board[r][c] != word.charAt(i)) {
            return false;
        }
        if (i == word.length() - 1) {
            return true;
        }

        board[r][c] = '#';
        boolean found = dfs(board, word, r, c - 1, i + 1) ||
                        dfs(board, word, r + 1, c, i + 1) ||
                        dfs(board, word, r, c + 1, i + 1) ||
                        dfs(board, word, r - 1, c, i + 1);
        board[r][c] = word.charAt(i);

        return found;
    }
}