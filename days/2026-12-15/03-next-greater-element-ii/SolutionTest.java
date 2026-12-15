import java.util.*;

public class SolutionTest {
    static int[] brute(int[] a) {
        int n = a.length;
        int[] r = new int[n];
        for (int i = 0; i < n; i++) {
            r[i] = -1;
            for (int k = 1; k < n; k++) if (a[(i + k) % n] > a[i]) { r[i] = a[(i + k) % n]; break; }
        }
        return r;
    }
    static void check(int[] a, int[] exp) {
        int[] got = new Solution().nextGreaterElements(a.clone());
        if (!Arrays.equals(got, exp)) throw new AssertionError("nums=" + Arrays.toString(a) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 1}, new int[]{2, -1, 2});
        check(new int[]{1, 2, 3, 4, 3}, new int[]{2, 3, 4, -1, 4});
        check(new int[]{5}, new int[]{-1});
        check(new int[]{7, 7, 7}, new int[]{-1, -1, -1});
        check(new int[]{-1000000000, 1000000000}, new int[]{1000000000, -1});
        check(new int[]{5, 4, 3, 2, 1}, new int[]{-1, 5, 5, 5, 5});
        int[] big = new int[10000];
        for (int i = 0; i < big.length; i++) big[i] = big.length - i;
        check(big, brute(big));
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(11) - 5;
            check(a, brute(a));
        }
        System.out.println("all tests ok");
    }
}
