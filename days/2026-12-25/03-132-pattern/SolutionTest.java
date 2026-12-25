import java.util.*;

public class SolutionTest {
    static boolean brute(int[] a) {
        int n = a.length;
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) for (int k = j + 1; k < n; k++)
            if (a[i] < a[k] && a[k] < a[j]) return true;
        return false;
    }
    static void check(int[] a, boolean exp) {
        boolean got = new Solution().find132pattern(a.clone());
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4}, false);
        check(new int[]{3, 1, 4, 2}, true);
        check(new int[]{-1, 3, 2, 0}, true);
        check(new int[]{1}, false);
        check(new int[]{1, 2}, false);
        check(new int[]{1, 1, 1, 1}, false);
        check(new int[]{3, 5, 0, 3, 4}, true);
        check(new int[]{1, 0, 1, -4, -3}, false);
        check(new int[]{-1000000000, 1000000000, 999999999}, true);
        check(new int[]{4, 3, 2, 1}, false);
        int[] big = new int[200000];
        for (int i = 0; i < big.length; i++) big[i] = i;
        check(big, false);
        Random r = new Random(456);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(9);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(11) - 5;
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
