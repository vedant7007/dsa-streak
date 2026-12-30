import java.util.*;

public class SolutionTest {
    static int best;

    static void dfs(int[][] g, int i, int j, int sum, int minPre) {
        sum += g[i][j];
        minPre = Math.min(minPre, sum);
        int m = g.length, n = g[0].length;
        if (i == m - 1 && j == n - 1) {
            best = Math.min(best, Math.max(1, 1 - minPre));
            return;
        }
        if (i + 1 < m) dfs(g, i + 1, j, sum, minPre);
        if (j + 1 < n) dfs(g, i, j + 1, sum, minPre);
    }

    static int brute(int[][] g) {
        best = Integer.MAX_VALUE;
        dfs(g, 0, 0, 0, 0);
        return best;
    }

    static void check(int[][] g, int exp) {
        int[][] copy = new int[g.length][];
        for (int i = 0; i < g.length; i++) copy[i] = g[i].clone();
        int got = new Solution().calculateMinimumHP(copy);
        if (got != exp) throw new AssertionError("dungeon=" + Arrays.deepToString(g) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{-2, -3, 3}, {-5, -10, 1}, {10, 30, -5}}, 7);
        check(new int[][]{{0}}, 1);
        check(new int[][]{{-1000}}, 1001);
        check(new int[][]{{1000}}, 1);
        check(new int[][]{{1, -3, 3}}, 3);
        check(new int[][]{{-3}, {5}, {-10}}, 9);
        check(new int[][]{{100}, {-1000}}, 901);
        int[][] big = new int[200][200];
        for (int[] row : big) Arrays.fill(row, -1000);
        check(big, 399 * 1000 + 1);
        Random rnd = new Random(9);
        for (int it = 0; it < 200; it++) {
            int m = 1 + rnd.nextInt(5), n = 1 + rnd.nextInt(5);
            int[][] g = new int[m][n];
            for (int i = 0; i < m; i++)
                for (int j = 0; j < n; j++) g[i][j] = rnd.nextInt(41) - 20;
            check(g, brute(g));
        }
        System.out.println("all tests ok");
    }
}
