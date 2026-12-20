import java.util.*;

public class SolutionTest {
    static int brute(int[] a, int k) {
        int n = a.length;
        long[] pre = new long[n + 1];
        for (int i = 0; i < n; i++) pre[i + 1] = pre[i] + a[i];
        long INF = Long.MAX_VALUE / 4;
        long[][] dp = new long[k + 1][n + 1];
        for (long[] row : dp) Arrays.fill(row, INF);
        dp[0][0] = 0;
        for (int j = 1; j <= k; j++)
            for (int i = 1; i <= n; i++)
                for (int p = j - 1; p < i; p++)
                    if (dp[j - 1][p] < INF) dp[j][i] = Math.min(dp[j][i], Math.max(dp[j - 1][p], pre[i] - pre[p]));
        return (int) dp[k][n];
    }
    static void check(int[] a, int k, int exp) {
        int got = new Solution().splitArray(a, k);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{7, 2, 5, 10, 8}, 2, 18);
        check(new int[]{1, 2, 3, 4, 5}, 2, 9);
        check(new int[]{5}, 1, 5);
        check(new int[]{0, 0, 0}, 2, 0);
        check(new int[]{1, 4, 4}, 3, 4);
        check(new int[]{2, 2, 2, 2}, 1, 8);
        int[] big = new int[1000];
        Arrays.fill(big, 1000000);
        check(big, 1, 1000000000);
        check(big, 50, 20000000);
        Random r = new Random(9);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(9);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(10);
            int k = 1 + r.nextInt(n);
            check(a, k, brute(a, k));
        }
        System.out.println("all tests passed");
    }
}
