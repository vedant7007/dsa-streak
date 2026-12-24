import java.util.*;

public class SolutionTest {
    static int brute(int n) {
        boolean[] on = new boolean[n + 1];
        for (int i = 1; i <= n; i++) for (int j = i; j <= n; j += i) on[j] = !on[j];
        int c = 0;
        for (int i = 1; i <= n; i++) if (on[i]) c++;
        return c;
    }
    static void check(int n, int exp) {
        int got = new Solution().bulbSwitch(n);
        if (got != exp) throw new AssertionError("n=" + n + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(3, 1);
        check(0, 0);
        check(1, 1);
        check(4, 2);
        check(99, 9);
        check(100, 10);
        check(1000000000, 31622);
        check(999950884, 31622);
        check(999950883, 31621);
        Random r = new Random(24);
        for (int t = 0; t < 200; t++) {
            int n = r.nextInt(500);
            check(n, brute(n));
        }
        System.out.println("all tests passed");
    }
}
