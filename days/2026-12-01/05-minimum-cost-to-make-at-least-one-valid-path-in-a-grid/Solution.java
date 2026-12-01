import java.util.*;

class Solution {
    public int minCost(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        int[][] dirs = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, Integer.MAX_VALUE);
        Deque<int[]> dq = new ArrayDeque<>();
        dist[0][0] = 0;
        dq.offerFirst(new int[]{0, 0});
        while (!dq.isEmpty()) {
            int[] cur = dq.pollFirst();
            int i = cur[0], j = cur[1];
            for (int d = 0; d < 4; d++) {
                int x = i + dirs[d][0], y = j + dirs[d][1];
                if (x < 0 || y < 0 || x >= m || y >= n) continue;
                int w = grid[i][j] == d + 1 ? 0 : 1;
                if (dist[i][j] + w < dist[x][y]) {
                    dist[x][y] = dist[i][j] + w;
                    if (w == 0) dq.offerFirst(new int[]{x, y});
                    else dq.offerLast(new int[]{x, y});
                }
            }
        }
        return dist[m - 1][n - 1];
    }
}
