import java.util.*;

public class SolutionTest {
    static int brute(int[][] m, int k) {
        int n = m.length;
        int[] all = new int[n * n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) all[i * n + j] = m[i][j];
        Arrays.sort(all);
        return all[k - 1];
    }
    static int[][] copy(int[][] m) {
        int[][] c = new int[m.length][];
        for (int i = 0; i < m.length; i++) c[i] = m[i].clone();
        return c;
    }
    static void check(int[][] m, int k, int exp) {
        int got = new Solution().kthSmallest(copy(m), k);
        if (got != exp) throw new AssertionError("matrix=" + Arrays.deepToString(m) + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[][]{{1, 5, 9}, {10, 11, 13}, {12, 13, 15}}, 8, 13);
        check(new int[][]{{-5}}, 1, -5);
        check(new int[][]{{2, 2}, {2, 2}}, 3, 2);
        check(new int[][]{{1, 2}, {1, 3}}, 2, 1);
        check(new int[][]{{-1000000000, 0}, {1000000000, 1000000000}}, 1, -1000000000);
        check(new int[][]{{-1000000000, 0}, {1000000000, 1000000000}}, 4, 1000000000);
        int n = 300;
        int[][] big = new int[n][n];
        for (int i = 0; i < n; i++) for (int j = 0; j < n; j++) big[i][j] = i + j;
        check(big, n * n, 2 * n - 2);
        check(big, 45000, brute(big, 45000));
        Random rnd = new Random(378);
        for (int t = 0; t < 200; t++) {
            int s = 1 + rnd.nextInt(5);
            int[][] m = new int[s][s];
            for (int i = 0; i < s; i++) for (int j = 0; j < s; j++) {
                int base = Math.max(i > 0 ? m[i - 1][j] : -10, j > 0 ? m[i][j - 1] : -10);
                m[i][j] = base + rnd.nextInt(3);
            }
            int k = 1 + rnd.nextInt(s * s);
            check(m, k, brute(m, k));
        }
        System.out.println("all tests ok");
    }
}
