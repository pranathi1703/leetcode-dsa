class Solution {
    public boolean exist(char[][] board, String word) {
        int rows = board.length;
        int cols = board[0].length;

        if (word.length() > rows * cols) {
            return false;
        }

        int[] boardCount = new int[128];
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                boardCount[board[r][c]]++;
            }
        }
        char[] w = word.toCharArray();
        for (char ch : w) {
            if (--boardCount[ch] < 0) {
                return false;
            }
        }

        if (boardCount[w[0]] > boardCount[w[w.length - 1]]) {
            for (int l = 0, r = w.length - 1; l < r; l++, r--) {
                char temp = w[l];
                w[l] = w[r];
                w[r] = temp;
            }
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == w[0] && dfs(board, w, r, c, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean dfs(char[][] board, char[] w, int r, int c, int i) {
        if (i == w.length) {
            return true;
        }
        if (r < 0 || r == board.length || c < 0 || c == board[0].length || board[r][c] != w[i]) {
            return false;
        }

        char temp = board[r][c];
        board[r][c] = '#'; 

        boolean found = dfs(board, w, r, c - 1, i + 1) ||
                        dfs(board, w, r + 1, c, i + 1) ||
                        dfs(board, w, r, c + 1, i + 1) ||
                        dfs(board, w, r - 1, c, i + 1);

        board[r][c] = temp; 
        return found;
    }
}