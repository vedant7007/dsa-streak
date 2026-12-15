import java.util.*;

public class SolutionTest {
    static List<String> norm(int[][] a) {
        List<String> l = new ArrayList<>();
        for (int[] x : a) l.add(Arrays.toString(x));
        Collections.sort(l);
        return l;
    }
    static int[][] brute(int[][] g) {
        int m = g.length, n = g[0].length;
        boolean[][] vis = new boolean[m][n];
        List<int[]> res = new ArrayList<>();
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++) {
                if (g[i][j] == 0 || vis[i][j]) continue;
                int r1 = i, c1 = j, r2 = i, c2 = j;
                Deque<int[]> q = new ArrayDeque<>();
                q.add(new int[]{i, j});
                vis[i][j] = true;
                while (!q.isEmpty()) {
                    int[] p = q.poll();
                    r1 = Math.min(r1, p[0]); c1 = Math.min(c1, p[1]);
                    r2 = Math.max(r2, p[0]); c2 = Math.max(c2, p[1]);
                    int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
                    for (int[] d : dirs) {
                        int x = p[0] + d[0], y = p[1] + d[1];
                        if (x >= 0 && y >= 0 && x < m && y < n && g[x][y] == 1 && !vis[x][y]) {
                            vis[x][y] = true;
                            q.add(new int[]{x, y});
                        }
                    }
                }
                res.add(new int[]{r1, c1, r2, c2});
            }
        return res.toArray(new int[0][]);
    }
    static void check(int[][] land, int[][] exp) {
        int[][] copy = new int[land.length][];
        for (int i = 0; i < land.length; i++) copy[i] = land[i].clone();
        List<String> got = norm(new Solution().findFarmland(copy)), e = norm(exp);
        if (!got.equals(e)) throw new AssertionError("land=" + Arrays.deepToString(land) + " expected " + e + " got " + got);
    }
    static int[][] randomRects(Random rnd, int m, int n) {
        int[][] g = new int[m][n];
        for (int t = 0; t < 6; t++) {
            int r1 = rnd.nextInt(m), c1 = rnd.nextInt(n);
            int r2 = r1 + rnd.nextInt(m - r1), c2 = c1 + rnd.nextInt(n - c1);
            boolean ok = true;
            for (int i = Math.max(0, r1 - 1); i <= Math.min(m - 1, r2 + 1) && ok; i++)
                for (int j = Math.max(0, c1 - 1); j <= Math.min(n - 1, c2 + 1); j++) {
                    boolean corner = (i < r1 || i > r2) && (j < c1 || j > c2);
                    if (!corner && g[i][j] == 1) { ok = false; break; }
                }
            if (!ok) continue;
            for (int i = r1; i <= r2; i++) for (int j = c1; j <= c2; j++) g[i][j] = 1;
        }
        return g;
    }
    public static void main(String[] args) {
        check(new int[][]{{1, 0, 0}, {0, 1, 1}, {0, 1, 1}}, new int[][]{{0, 0, 0, 0}, {1, 1, 2, 2}});
        check(new int[][]{{1, 1}, {1, 1}}, new int[][]{{0, 0, 1, 1}});
        check(new int[][]{{0}}, new int[0][]);
        check(new int[][]{{1}}, new int[][]{{0, 0, 0, 0}});
        check(new int[][]{{1, 0, 1, 0, 1}}, new int[][]{{0, 0, 0, 0}, {0, 2, 0, 2}, {0, 4, 0, 4}});
        check(new int[][]{{1, 0}, {0, 1}}, new int[][]{{0, 0, 0, 0}, {1, 1, 1, 1}});
        int[][] big = new int[300][300];
        for (int[] row : big) Arrays.fill(row, 1);
        check(big, new int[][]{{0, 0, 299, 299}});
        Random rnd = new Random(15);
        for (int t = 0; t < 200; t++) {
            int[][] g = randomRects(rnd, 1 + rnd.nextInt(8), 1 + rnd.nextInt(8));
            check(g, brute(g));
        }
        System.out.println("all tests ok");
    }
}
