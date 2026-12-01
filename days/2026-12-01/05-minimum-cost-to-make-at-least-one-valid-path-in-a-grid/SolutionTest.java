import java.util.*;

public class SolutionTest {
    static int brute(int[][] g) {
        int m = g.length, n = g[0].length;
        int[][] dr = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
        int[][] d = new int[m][n];
        for (int[] r : d) Arrays.fill(r, 1 << 29);
        d[0][0] = 0;
        boolean ch = true;
        while (ch) {
            ch = false;
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) for (int k = 0; k < 4; k++) {
                int x = i + dr[k][0], y = j + dr[k][1];
                if (x < 0 || y < 0 || x >= m || y >= n) continue;
                int c = d[i][j] + (g[i][j] == k + 1 ? 0 : 1);
                if (c < d[x][y]) { d[x][y] = c; ch = true; }
            }
        }
        return d[m - 1][n - 1];
    }

    static int[][] copy(int[][] g) {
        int[][] c = new int[g.length][];
        for (int i = 0; i < g.length; i++) c[i] = g[i].clone();
        return c;
    }

    static void check(int[][] g, int exp) {
        int got = new Solution().minCost(copy(g));
        if (got != exp) throw new AssertionError("grid=" + Arrays.deepToString(g) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 1, 1, 1}, {2, 2, 2, 2}, {1, 1, 1, 1}, {2, 2, 2, 2}}, 3);
        check(new int[][]{{1, 1, 3}, {3, 2, 2}, {1, 1, 4}}, 0);
        check(new int[][]{{1, 2}, {4, 3}}, 1);
        check(new int[][]{{4}}, 0);
        check(new int[][]{{2, 2, 2}}, 2);
        check(new int[][]{{1}, {1}, {1}}, 2);
        check(new int[][]{{3}, {3}, {3}}, 0);
        int[][] big = new int[100][100];
        for (int[] r : big) Arrays.fill(r, 4);
        check(big, 198);
        Random rnd = new Random(5);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(5), n = 1 + rnd.nextInt(5);
            int[][] g = new int[m][n];
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) g[i][j] = 1 + rnd.nextInt(4);
            check(g, brute(g));
        }
        System.out.println("all tests passed");
    }
}
