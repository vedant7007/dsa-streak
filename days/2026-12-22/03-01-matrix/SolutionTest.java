import java.util.*;

public class SolutionTest {
    static void check(int[][] mat, int[][] exp) {
        int[][] got = new Solution().updateMatrix(mat);
        if (!Arrays.deepEquals(got, exp)) throw new AssertionError(Arrays.deepToString(mat) + " expected " + Arrays.deepToString(exp) + " got " + Arrays.deepToString(got));
    }
    static int[][] brute(int[][] mat) {
        int m = mat.length, n = mat[0].length;
        int[][] r = new int[m][n];
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) {
            int best = Integer.MAX_VALUE;
            for (int a = 0; a < m; a++) for (int b = 0; b < n; b++)
                if (mat[a][b] == 0) best = Math.min(best, Math.abs(a - i) + Math.abs(b - j));
            r[i][j] = best;
        }
        return r;
    }
    public static void main(String[] args) {
        check(new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}}, new int[][]{{0, 0, 0}, {0, 1, 0}, {0, 0, 0}});
        check(new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 1, 1}}, new int[][]{{0, 0, 0}, {0, 1, 0}, {1, 2, 1}});
        check(new int[][]{{0}}, new int[][]{{0}});
        check(new int[][]{{1, 1, 1, 0}}, new int[][]{{3, 2, 1, 0}});
        check(new int[][]{{1}, {1}, {0}}, new int[][]{{2}, {1}, {0}});
        int[][] big = new int[100][100];
        for (int[] row : big) Arrays.fill(row, 1);
        big[0][0] = 0;
        int[][] got = new Solution().updateMatrix(big);
        if (got[99][99] != 198) throw new AssertionError("big grid corner expected 198 got " + got[99][99]);
        Random r = new Random(542);
        for (int t = 0; t < 200; t++) {
            int m = 1 + r.nextInt(6), n = 1 + r.nextInt(6);
            int[][] mat = new int[m][n];
            for (int[] row : mat) for (int j = 0; j < n; j++) row[j] = r.nextInt(3) == 0 ? 0 : 1;
            mat[r.nextInt(m)][r.nextInt(n)] = 0;
            int[][] copy = new int[m][];
            for (int i = 0; i < m; i++) copy[i] = mat[i].clone();
            check(copy, brute(mat));
        }
        System.out.println("all tests passed");
    }
}
