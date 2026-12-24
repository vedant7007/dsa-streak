import java.util.*;

public class SolutionTest {
    static int brute(int[][] a, int t) {
        int n = a.length, m = a[0].length, c = 0;
        for (int x1 = 0; x1 < n; x1++) for (int y1 = 0; y1 < m; y1++)
            for (int x2 = x1; x2 < n; x2++) for (int y2 = y1; y2 < m; y2++) {
                int s = 0;
                for (int x = x1; x <= x2; x++) for (int y = y1; y <= y2; y++) s += a[x][y];
                if (s == t) c++;
            }
        return c;
    }
    static void check(int[][] a, int t, int exp) {
        int got = new Solution().numSubmatrixSumTarget(a, t);
        if (got != exp) throw new AssertionError(Arrays.deepToString(a) + " t=" + t + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[][]{{0, 1, 0}, {1, 1, 1}, {0, 1, 0}}, 0, 4);
        check(new int[][]{{1, -1}, {-1, 1}}, 0, 5);
        check(new int[][]{{904}}, 0, 0);
        check(new int[][]{{5}}, 5, 1);
        check(new int[][]{{0, 0}, {0, 0}}, 0, 9);
        check(new int[][]{{-1, -1, -1}}, -2, 2);
        check(new int[][]{{1000}, {1000}}, 100000000, 0);
        int[][] big = new int[100][100];
        for (int[] row : big) Arrays.fill(row, 1000);
        check(big, 10000000, 1);
        check(big, 0, 0);
        Random r = new Random(1074);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(5), m = 1 + r.nextInt(5);
            int[][] a = new int[n][m];
            for (int[] row : a) for (int j = 0; j < m; j++) row[j] = r.nextInt(7) - 3;
            int tg = r.nextInt(9) - 4;
            check(a, tg, brute(a, tg));
        }
        System.out.println("all tests passed");
    }
}
