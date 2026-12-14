
class Solution {

    private int countPyramidsHelper(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dp = new int[rows][cols];
        int result = 0;
        for (int i = 0; i < rows; i++) {
            dp[i] = grid[i].clone();
        }
        for (int i = 1; i < rows; i++) {
            for (int j = 1; j < cols - 1; j++) 
                if (grid[i][j] == 1) {
                    dp[i][j] = Math.min(
                        dp[i - 1][j - 1],
                        Math.min(dp[i - 1][j], dp[i - 1][j + 1])
                    ) + 1;

                    result += dp[i][j] - 1;
                }
            }
            return result;
        }

    

    public int countPyramids(int[][] grid) {

        int result = countPyramidsHelper(grid);

        int rows = grid.length;
        int[][] reversed = new int[rows][];

        for (int i = 0; i < rows; i++) {
            reversed[i] = grid[rows - 1 - i].clone();
        }

        result += countPyramidsHelper(reversed);

        return result;
    }

}