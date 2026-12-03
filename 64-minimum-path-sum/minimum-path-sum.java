class Solution {
    public int minPathSum(int[][] grid) {
        int row = grid.length;
        int col = grid[0].length;
        int[][] dp=new int[row][col];
        for(int[] r : dp){
            Arrays.fill(r,-1);
        }
        return mps(grid, col - 1, row - 1, 0, 0,dp);
    }
    public int mps(int[][] grid, int col, int row, int i, int j, int[][] dp) {
        if (i == row && j == col) {
            return grid[i][j];
        }
        if (i > row || j > col) {
            return 9999999;
        }
        if(dp[i][j]!=-1){
            return dp[i][j];
        }
        int down = grid[i][j] + mps(grid, col, row, i + 1, j,dp);
        int right = grid[i][j] + mps(grid, col, row, i, j + 1,dp);
        dp[i][j]=Math.min(down, right);
        return dp[i][j];
    }
}
