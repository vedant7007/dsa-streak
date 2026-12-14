import java.util.*;

public class SolutionTest {
    static int brute(int[][] g) {
        int m = g.length, n = g[0].length, cnt = 0;
        for (int r = 0; r < m; r++)
            for (int c = 0; c < n; c++)
                for (int dir = -1; dir <= 1; dir += 2)
                    for (int h = 2; ; h++) {
                        boolean ok = true;
                        for (int k = 0; k < h && ok; k++) {
                            int i = r + dir * k;
                            if (i < 0 || i >= m) { ok = false; break; }
                            for (int j = c - k; j <= c + k; j++)
                                if (j < 0 || j >= n || g[i][j] == 0) { ok = false; break; }
                        }
                        if (!ok) break;
                        cnt++;
                    }
        return cnt;
    }
    static int[][] copy(int[][] g) {
        int[][] c = new int[g.length][];
        for (int i = 0; i < g.length; i++) c[i] = g[i].clone();
        return c;
    }
    static void check(int[][] g, int exp) {
        int got = new Solution().countPyramids(copy(g));
        if (got != exp) throw new AssertionError("grid=" + Arrays.deepToString(g) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[][]{{0, 1, 1, 0}, {1, 1, 1, 1}}, 2);
        check(new int[][]{{1, 1, 1}, {1, 1, 1}}, 2);
        check(new int[][]{{1, 1, 1, 1, 0}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {0, 1, 0, 0, 1}}, 13);
        check(new int[][]{{1}}, 0);
        check(new int[][]{{1, 1, 1, 1}}, 0);
        check(new int[][]{{1}, {1}, {1}}, 0);
        check(new int[][]{{0, 0}, {0, 0}}, 0);
        int[][] big = new int[300][300];
        for (int[] row : big) Arrays.fill(row, 1);
        check(new int[][]{{1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}}, brute(new int[][]{{1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}}));
        int bigGot = new Solution().countPyramids(copy(big));
        if (bigGot != brute(big)) throw new AssertionError("300x300 all ones mismatch");
        Random rnd = new Random(11);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(6), n = 1 + rnd.nextInt(6);
            int[][] g = new int[m][n];
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) g[i][j] = rnd.nextInt(5) == 0 ? 0 : 1;
            check(g, brute(g));
        }
        System.out.println("all tests ok");
    }
}
