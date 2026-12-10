import java.util.*;

public class SolutionTest {
    // water level of each cell = min over all escape paths of the max height on that path; iterate to fixpoint
    static int brute(int[][] h) {
        int m = h.length, n = h[0].length;
        int[][] w = new int[m][n];
        for (int i = 0; i < m; i++)
            for (int j = 0; j < n; j++)
                w[i][j] = (i == 0 || j == 0 || i == m - 1 || j == n - 1) ? h[i][j] : Integer.MAX_VALUE;
        boolean ch = true;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (ch) {
            ch = false;
            for (int i = 1; i < m - 1; i++)
                for (int j = 1; j < n - 1; j++)
                    for (int[] d : dirs) {
                        int v = Math.max(h[i][j], w[i + d[0]][j + d[1]]);
                        if (v < w[i][j]) { w[i][j] = v; ch = true; }
                    }
        }
        int s = 0;
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) s += w[i][j] - h[i][j];
        return s;
    }

    static void check(int[][] h, int exp) {
        int got = new Solution().trapRainWater(h);
        if (got != exp) throw new AssertionError(Arrays.deepToString(h) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 4, 3, 1, 3, 2}, {3, 2, 1, 3, 2, 4}, {2, 3, 3, 2, 3, 1}}, 4);
        check(new int[][]{{3, 3, 3, 3, 3}, {3, 2, 2, 2, 3}, {3, 2, 1, 2, 3}, {3, 2, 2, 2, 3}, {3, 3, 3, 3, 3}}, 10);
        check(new int[][]{{5}}, 0);
        check(new int[][]{{1, 2, 3}, {4, 0, 6}}, 0);
        check(new int[][]{{5, 5, 5}, {5, 0, 5}, {5, 5, 5}}, 5);
        check(new int[][]{{5, 5, 5}, {5, 0, 2}, {5, 5, 5}}, 2);
        check(new int[][]{{20000, 20000, 20000}, {20000, 0, 20000}, {20000, 20000, 20000}}, 20000);
        check(new int[][]{{2, 2, 2, 2}, {2, 2, 2, 2}, {2, 2, 2, 2}}, 0);
        int[][] big = new int[200][200];
        for (int[] row : big) Arrays.fill(row, 20000);
        for (int i = 1; i < 199; i++) for (int j = 1; j < 199; j++) big[i][j] = 0;
        check(big, 198 * 198 * 20000);
        Random rnd = new Random(23);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(6), n = 1 + rnd.nextInt(6);
            int[][] h = new int[m][n];
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) h[i][j] = rnd.nextInt(8);
            check(h, brute(h));
        }
        System.out.println("all tests passed");
    }
}
