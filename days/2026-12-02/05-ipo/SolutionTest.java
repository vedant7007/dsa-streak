import java.util.*;

public class SolutionTest {
    static long best;

    static void brute(int k, long w, int[] p, int[] c, boolean[] used) {
        best = Math.max(best, w);
        if (k == 0) return;
        for (int i = 0; i < p.length; i++) {
            if (!used[i] && c[i] <= w) {
                used[i] = true;
                brute(k - 1, w + p[i], p, c, used);
                used[i] = false;
            }
        }
    }

    static void check(int k, int w, int[] p, int[] c, int exp) {
        int got = new Solution().findMaximizedCapital(k, w, p.clone(), c.clone());
        if (got != exp) throw new AssertionError("k=" + k + " w=" + w + " profits=" + Arrays.toString(p) + " capital=" + Arrays.toString(c) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(2, 0, new int[]{1, 2, 3}, new int[]{0, 1, 1}, 4);
        check(3, 0, new int[]{1, 2, 3}, new int[]{0, 1, 2}, 6);
        check(1, 0, new int[]{5}, new int[]{1}, 0);
        check(5, 3, new int[]{0, 0}, new int[]{0, 0}, 3);
        check(10, 0, new int[]{1, 1, 1}, new int[]{0, 0, 0}, 3);
        check(1, 1000000000, new int[]{10000}, new int[]{1000000000}, 1000010000);
        int n = 100000;
        int[] bp = new int[n], bc = new int[n];
        for (int i = 0; i < n; i++) { bp[i] = 1; bc[i] = i; }
        check(100000, 0, bp, bc, 100000);
        Random r = new Random(21);
        for (int t = 0; t < 200; t++) {
            int m = 1 + r.nextInt(6);
            int[] p = new int[m], c = new int[m];
            for (int i = 0; i < m; i++) { p[i] = r.nextInt(6); c[i] = r.nextInt(8); }
            int k = 1 + r.nextInt(m + 1), w = r.nextInt(4);
            best = 0;
            brute(k, w, p, c, new boolean[m]);
            check(k, w, p, c, (int) best);
        }
        System.out.println("all tests passed");
    }
}
