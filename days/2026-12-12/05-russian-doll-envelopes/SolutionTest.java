import java.util.*;

public class SolutionTest {
    static int brute(int[][] env) {
        int n = env.length;
        int[][] e = new int[n][];
        for (int i = 0; i < n; i++) e[i] = env[i].clone();
        Arrays.sort(e, (a, b) -> a[0] - b[0]);
        int[] f = new int[n];
        int best = 0;
        for (int i = 0; i < n; i++) {
            f[i] = 1;
            for (int j = 0; j < i; j++)
                if (e[j][0] < e[i][0] && e[j][1] < e[i][1]) f[i] = Math.max(f[i], f[j] + 1);
            best = Math.max(best, f[i]);
        }
        return best;
    }
    static int[][] copy(int[][] a) {
        int[][] b = new int[a.length][];
        for (int i = 0; i < a.length; i++) b[i] = a[i].clone();
        return b;
    }
    static void check(int[][] env, int exp) {
        int got = new Solution().maxEnvelopes(copy(env));
        if (got != exp) throw new AssertionError("envelopes=" + Arrays.deepToString(env) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[][]{{5, 4}, {6, 4}, {6, 7}, {2, 3}}, 3);
        check(new int[][]{{1, 1}, {1, 1}, {1, 1}}, 1);
        check(new int[][]{{7, 7}}, 1);
        check(new int[][]{{1, 1}, {2, 2}, {3, 3}, {4, 4}}, 4);
        check(new int[][]{{1, 5}, {1, 6}, {1, 7}}, 1);
        check(new int[][]{{4, 5}, {4, 6}, {6, 7}, {2, 3}, {1, 1}}, 4);
        int[][] big = new int[100000][];
        for (int i = 0; i < big.length; i++) big[i] = new int[]{i + 1, i + 1};
        check(big, 100000);
        Random rnd = new Random(99);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(12);
            int[][] e = new int[n][];
            for (int i = 0; i < n; i++) e[i] = new int[]{1 + rnd.nextInt(6), 1 + rnd.nextInt(6)};
            check(e, brute(e));
        }
        System.out.println("all tests passed");
    }
}
