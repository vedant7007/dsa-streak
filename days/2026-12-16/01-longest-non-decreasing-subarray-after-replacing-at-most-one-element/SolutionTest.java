import java.util.*;

public class SolutionTest {
    static int run(int[] a) {
        int best = 1, cur = 1;
        for (int i = 1; i < a.length; i++) { cur = a[i] >= a[i - 1] ? cur + 1 : 1; best = Math.max(best, cur); }
        return best;
    }
    static int brute(int[] a) {
        int best = run(a);
        for (int i = 0; i < a.length; i++) {
            int old = a[i];
            for (int v = -7; v <= 7; v++) { a[i] = v; best = Math.max(best, run(a)); }
            a[i] = old;
        }
        return best;
    }
    static void check(int[] a, int exp) {
        int got = new Solution().longestSubarray(a.clone());
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 1, 2}, 4);
        check(new int[]{2, 2, 2, 2, 2}, 5);
        check(new int[]{7}, 1);
        check(new int[]{5, 1}, 2);
        check(new int[]{5, 4, 3, 2, 1}, 2);
        check(new int[]{1, 2, 9, 3, 4}, 5);
        check(new int[]{1, 5, 2, 0, 6}, 3);
        check(new int[]{-1000000000, 1000000000, -1000000000, 1000000000}, 4);
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = i;
        big[50000] = -5;
        check(big, 100000);
        Random rnd = new Random(16);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(8);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(11) - 5;
            check(a, brute(a));
        }
        System.out.println("all tests ok");
    }
}
