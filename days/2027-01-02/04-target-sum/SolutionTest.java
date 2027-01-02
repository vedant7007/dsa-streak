import java.util.*;

public class SolutionTest {
    static int brute(int[] a, int i, int cur, int t) {
        if (i == a.length) return cur == t ? 1 : 0;
        return brute(a, i + 1, cur + a[i], t) + brute(a, i + 1, cur - a[i], t);
    }

    static void check(int[] a, int t, int exp) {
        int got = new Solution().findTargetSumWays(a, t);
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(a) + " target=" + t + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{1, 1, 1, 1, 1}, 3, 5);
        check(new int[]{1}, 1, 1);
        check(new int[]{1}, 2, 0);
        check(new int[]{0}, 0, 2);
        check(new int[]{0, 0, 1}, 1, 4);
        check(new int[]{1, 2, 3}, -6, 1);
        check(new int[]{1000}, -1000, 1);
        check(new int[]{2, 2}, 1, 0);
        check(new int[]{100}, -200, 0);
        int[] ones = new int[20];
        Arrays.fill(ones, 1);
        check(ones, 0, 184756);
        int[] zeros = new int[20];
        check(zeros, 0, 1 << 20);
        Random rnd = new Random(494);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(6);
            int t = rnd.nextInt(21) - 10;
            check(a, t, brute(a, 0, 0, t));
        }
        System.out.println("all tests ok");
    }
}
