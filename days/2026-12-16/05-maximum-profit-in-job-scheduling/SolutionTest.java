import java.util.*;

public class SolutionTest {
    static int brute(int[] s, int[] e, int[] p) {
        int n = s.length, best = 0;
        for (int mask = 0; mask < (1 << n); mask++) {
            boolean ok = true;
            int sum = 0;
            for (int i = 0; i < n && ok; i++) {
                if ((mask >> i & 1) == 0) continue;
                sum += p[i];
                for (int j = i + 1; j < n; j++) {
                    if ((mask >> j & 1) == 0) continue;
                    if (s[i] < e[j] && s[j] < e[i]) { ok = false; break; }
                }
            }
            if (ok) best = Math.max(best, sum);
        }
        return best;
    }
    static void check(int[] s, int[] e, int[] p, int exp) {
        int got = new Solution().jobScheduling(s.clone(), e.clone(), p.clone());
        if (got != exp) throw new AssertionError("start=" + Arrays.toString(s) + " end=" + Arrays.toString(e) + " profit=" + Arrays.toString(p) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 3}, new int[]{3, 4, 5, 6}, new int[]{50, 10, 40, 70}, 120);
        check(new int[]{1, 2, 3, 4, 6}, new int[]{3, 5, 10, 6, 9}, new int[]{20, 20, 100, 70, 60}, 150);
        check(new int[]{1, 1, 1}, new int[]{2, 3, 4}, new int[]{5, 6, 4}, 6);
        check(new int[]{5}, new int[]{9}, new int[]{7}, 7);
        check(new int[]{1, 2, 3}, new int[]{2, 3, 4}, new int[]{1, 1, 1}, 3);
        check(new int[]{1, 1}, new int[]{1000000000, 1000000000}, new int[]{10000, 9999}, 10000);
        int n = 50000;
        int[] bs = new int[n], be = new int[n], bp = new int[n];
        for (int i = 0; i < n; i++) { bs[i] = i + 1; be[i] = i + 2; bp[i] = 10000; }
        check(bs, be, bp, 500000000);
        Random rnd = new Random(1235);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(10);
            int[] s = new int[m], e = new int[m], p = new int[m];
            for (int i = 0; i < m; i++) {
                s[i] = 1 + rnd.nextInt(10);
                e[i] = s[i] + 1 + rnd.nextInt(5);
                p[i] = 1 + rnd.nextInt(20);
            }
            check(s, e, p, brute(s, e, p));
        }
        System.out.println("all tests ok");
    }
}
