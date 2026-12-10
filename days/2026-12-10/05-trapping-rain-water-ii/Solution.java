import java.util.*;

class Solution {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length, n = heightMap[0].length;
        if (m < 3 || n < 3) return 0;
        boolean[][] vis = new boolean[m][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i == 0 || j == 0 || i == m - 1 || j == n - 1) {
                    pq.add(new int[]{heightMap[i][j], i, j});
                    vis[i][j] = true;
                }
            }
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int ans = 0;
        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            for (int[] d : dirs) {
                int x = cur[1] + d[0], y = cur[2] + d[1];
                if (x < 0 || y < 0 || x >= m || y >= n || vis[x][y]) continue;
                vis[x][y] = true;
                ans += Math.max(0, cur[0] - heightMap[x][y]);
                pq.add(new int[]{Math.max(cur[0], heightMap[x][y]), x, y});
            }
        }
        return ans;
    }
}
