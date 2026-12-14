class Solution {
    public int countPyramids(int[][] grid) {
        int m = grid.length;
        int[][] rev = new int[m][];
        for (int i = 0; i < m; i++) rev[m - 1 - i] = grid[i];
        return count(grid) + count(rev);
    }
    int count(int[][] g) {
        int m = g.length, n = g[0].length, ans = 0;
        int[][] dp = new int[m][n];
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0) continue;
                if (i == m - 1 || j == 0 || j == n - 1) dp[i][j] = 1;
                else dp[i][j] = 1 + Math.min(dp[i + 1][j], Math.min(dp[i + 1][j - 1], dp[i + 1][j + 1]));
                ans += dp[i][j] - 1;
            }
        }
        return ans;
    }
}
