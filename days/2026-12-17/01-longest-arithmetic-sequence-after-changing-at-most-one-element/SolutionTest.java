import java.util.*;

public class SolutionTest {
    static int run(int[] a) {
        int best = Math.min(a.length, 2), cur = 2;
        for (int i = 2; i < a.length; i++) {
            cur = a[i] - a[i - 1] == a[i - 1] - a[i - 2] ? cur + 1 : 2;
            best = Math.max(best, cur);
        }
        return best;
    }
    static int brute(int[] a) {
        int best = run(a);
        for (int i = 0; i < a.length; i++) {
            int old = a[i];
            for (int v = -30; v <= 40; v++) { a[i] = v; best = Math.max(best, run(a)); }
            a[i] = old;
        }
        return best;
    }
    static void check(int[] a, int exp) {
        int got = new Solution().longestArithmetic(a.clone());
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{9, 7, 5, 10, 1}, 5);
        check(new int[]{1, 2, 6, 7}, 3);
        check(new int[]{5, 5, 5, 5}, 4);
        check(new int[]{1, 2, 3, 100}, 4);
        check(new int[]{100, 2, 3, 4}, 4);
        check(new int[]{1, 2, 4, 8, 16}, 3);
        check(new int[]{1, 3, 100, 7, 9, 11}, 6);
        check(new int[]{1, 2, 100, 7, 9}, 3);
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = 1 + i;
        big[50000] = 7;
        check(big, 100000);
        Random rnd = new Random(17);
        for (int t = 0; t < 200; t++) {
            int n = 4 + rnd.nextInt(5);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(6);
            check(a, brute(a));
        }
        System.out.println("all tests ok");
    }
}
