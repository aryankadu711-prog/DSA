class Solution {
    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;
        
        // Frequency pruning: if board doesn't have enough of some character, return false early
        int[] freq = new int[128];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                freq[board[i][j]]++;
            }
        }
        for (char c : word.toCharArray()) {
            freq[c]--;
            if (freq[c] < 0) return false;
        }
        
        // Optimization: reverse word if the last character is rarer than the first,
        // to reduce branching factor at the start of DFS
        if (freq[word.charAt(0)] > freq[word.charAt(word.length() - 1)]) {
            word = new StringBuilder(word).reverse().toString();
        }
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }
        return false;
    }
    
    private boolean dfs(char[][] board, String word, int i, int j, int idx) {
        if (idx == word.length()) return true;
        if (i < 0 || i >= board.length || j < 0 || j >= board[0].length) return false;
        if (board[i][j] != word.charAt(idx)) return false;
        
        char tmp = board[i][j];
        board[i][j] = '#'; // mark as visited
        
        boolean found = dfs(board, word, i + 1, j, idx + 1)
                     || dfs(board, word, i - 1, j, idx + 1)
                     || dfs(board, word, i, j + 1, idx + 1)
                     || dfs(board, word, i, j - 1, idx + 1);
        
        board[i][j] = tmp; // backtrack
        return found;
    }
}