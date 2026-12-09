import java.util.*;

public class SolutionTest {
    static int brute(int[] a) {
        int n = a.length;
        int[] dp = new int[n];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;
        for (int i = 0; i < n; i++) {
            if (dp[i] == Integer.MAX_VALUE) continue;
            for (int j = 1; j <= a[i] && i + j < n; j++) dp[i + j] = Math.min(dp[i + j], dp[i] + 1);
        }
        return dp[n - 1];
    }

    static void check(int[] a, int exp, String name) {
        int got = new Solution().jump(a);
        if (got != exp) throw new AssertionError(name + ": expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{2,3,1,1,4}, 2, "ex1");
        check(new int[]{2,3,0,1,4}, 2, "ex2");
        check(new int[]{0}, 0, "single");
        check(new int[]{1,1,1,1}, 3, "all ones");
        check(new int[]{5,0,0,0,0}, 1, "one big jump");
        check(new int[]{1,2}, 1, "two elements");
        Random r = new Random(11);
        int done = 0;
        while (done < 200) {
            int n = 1 + r.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(4);
            int b = brute(a);
            if (b == Integer.MAX_VALUE) continue;
            check(a, b, "random " + done);
            done++;
        }
        System.out.println("All tests passed");
    }
}
