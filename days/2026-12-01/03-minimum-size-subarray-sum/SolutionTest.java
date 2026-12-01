import java.util.*;

public class SolutionTest {
    static int brute(int t, int[] a) {
        int best = 0;
        for (int i = 0; i < a.length; i++) {
            long s = 0;
            for (int j = i; j < a.length; j++) {
                s += a[j];
                if (s >= t) { if (best == 0 || j - i + 1 < best) best = j - i + 1; break; }
            }
        }
        return best;
    }

    static void check(int t, int[] a, int exp) {
        int got = new Solution().minSubArrayLen(t, a);
        if (got != exp) throw new AssertionError("target=" + t + " nums=" + Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(7, new int[]{2, 3, 1, 2, 4, 3}, 2);
        check(4, new int[]{1, 4, 4}, 1);
        check(11, new int[]{1, 1, 1, 1, 1, 1, 1, 1}, 0);
        check(1, new int[]{1}, 1);
        check(2, new int[]{1}, 0);
        check(15, new int[]{1, 2, 3, 4, 5}, 5);
        int[] big = new int[100000];
        Arrays.fill(big, 10000);
        check(1000000000, big, 100000);
        check(1000000001, big, 0);
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + rnd.nextInt(10);
            int tg = 1 + rnd.nextInt(60);
            check(tg, a, brute(tg, a));
        }
        System.out.println("all tests passed");
    }
}
