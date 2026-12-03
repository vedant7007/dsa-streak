import java.util.*;

public class SolutionTest {
    static void check(int[] a, boolean exp) {
        boolean got = new Solution().canPartition(a.clone());
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    static boolean brute(int[] a) {
        int n = a.length, sum = 0;
        for (int x : a) sum += x;
        for (int mask = 0; mask < (1 << n); mask++) {
            int s = 0;
            for (int i = 0; i < n; i++) if ((mask >> i & 1) == 1) s += a[i];
            if (2 * s == sum) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        check(new int[]{1, 5, 11, 5}, true);
        check(new int[]{1, 2, 3, 5}, false);
        check(new int[]{1}, false);
        check(new int[]{100, 100}, true);
        check(new int[]{2, 2, 3, 5}, false);
        check(new int[]{1, 1, 1, 1}, true);
        int[] big = new int[200];
        Arrays.fill(big, 100);
        check(big, true);
        big[0] = 99;
        check(big, false);
        Random r = new Random(416);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + r.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + r.nextInt(20);
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
