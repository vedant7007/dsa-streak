import java.util.*;

public class SolutionTest {
    static int brute(int n, int[] r) {
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 0; i <= n; i++) {
            int lo = Math.max(0, i - r[i]), hi = Math.min(n, i + r[i]);
            if (dp[lo] == Integer.MAX_VALUE) continue;
            for (int j = lo + 1; j <= hi; j++) dp[j] = Math.min(dp[j], dp[lo] + 1);
        }
        return dp[n] == Integer.MAX_VALUE ? -1 : dp[n];
    }

    static void check(int n, int[] r, int exp) {
        int got = new Solution().minTaps(n, r.clone());
        if (got != exp) throw new AssertionError("n=" + n + " ranges=" + Arrays.toString(r) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(5, new int[]{3, 4, 1, 1, 0, 0}, 1);
        check(3, new int[]{0, 0, 0, 0}, -1);
        check(1, new int[]{0, 0}, -1);
        check(1, new int[]{1, 0}, 1);
        check(1, new int[]{0, 1}, 1);
        check(7, new int[]{1, 2, 1, 0, 2, 1, 0, 1}, 3);
        check(8, new int[]{4, 0, 0, 0, 0, 0, 0, 0, 4}, 2);
        check(8, new int[]{4, 0, 0, 0, 4, 0, 0, 0, 4}, 1);
        check(4, new int[]{1, 0, 0, 0, 1}, -1);
        check(5, new int[]{0, 0, 0, 0, 0, 100}, 1);
        int n = 10000;
        int[] big = new int[n + 1];
        for (int i = 0; i <= n; i++) big[i] = 1;
        check(n, big, brute(n, big));
        Random rnd = new Random(1326);
        for (int it = 0; it < 300; it++) {
            int m = 1 + rnd.nextInt(15);
            int[] r = new int[m + 1];
            for (int i = 0; i <= m; i++) r[i] = rnd.nextInt(4);
            check(m, r, brute(m, r));
        }
        System.out.println("all tests ok");
    }
}
