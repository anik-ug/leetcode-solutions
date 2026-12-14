class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int ans = count(grid, m, n);

        // flip rows vertically to count inverse pyramids
        for (int i = 0, j = m - 1; i < j; i++, j--) {
            int[] tmp = grid[i];
            grid[i] = grid[j];
            grid[j] = tmp;
        }
        return ans + count(grid, m, n);
    }

    private int count(int[][] g, int m, int n) {
        int[][] dp = new int[m][n];
        int total = 0;
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) continue;
                if (i == m - 1 || j == 0 || j == n - 1) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = 1 + Math.min(dp[i + 1][j - 1],
                                  Math.min(dp[i + 1][j], dp[i + 1][j + 1]));
                }
                total += dp[i][j] - 1;
            }
        }
        return total;
    }
}