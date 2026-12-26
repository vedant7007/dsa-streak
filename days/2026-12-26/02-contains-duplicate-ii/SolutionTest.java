import java.util.*;

public class SolutionTest {
    static boolean brute(int[] a, int k) {
        for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length && j - i <= k; j++)
            if (a[i] == a[j]) return true;
        return false;
    }
    static void check(int[] a, int k, boolean exp) {
        boolean got = new Solution().containsNearbyDuplicate(a.clone(), k);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 1}, 3, true);
        check(new int[]{1, 0, 1, 1}, 1, true);
        check(new int[]{1, 2, 3, 1, 2, 3}, 2, false);
        check(new int[]{1}, 0, false);
        check(new int[]{1, 1}, 0, false);
        check(new int[]{1, 1}, 100000, true);
        check(new int[]{-1000000000, 5, -1000000000}, 2, true);
        check(new int[]{-1000000000, 5, -1000000000}, 1, false);
        int[] big = new int[100000];
        for (int i = 0; i < big.length; i++) big[i] = i;
        check(big, 100000, false);
        Random r = new Random(219);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(7) - 3;
            int k = r.nextInt(n + 2);
            check(a, k, brute(a, k));
        }
        System.out.println("all tests passed");
    }
}
