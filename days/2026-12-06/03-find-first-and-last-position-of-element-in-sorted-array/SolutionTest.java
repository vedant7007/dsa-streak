import java.util.*;

public class SolutionTest {
    static int[] brute(int[] a, int t) {
        int f = -1, l = -1;
        for (int i = 0; i < a.length; i++) if (a[i] == t) { if (f == -1) f = i; l = i; }
        return new int[]{f, l};
    }

    static void check(int[] a, int t, int[] exp) {
        int[] got = new Solution().searchRange(a.clone(), t);
        if (!Arrays.equals(got, exp))
            throw new AssertionError(Arrays.toString(a) + " t=" + t + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(got));
    }

    public static void main(String[] args) {
        check(new int[]{5, 7, 7, 8, 8, 10}, 8, new int[]{3, 4});
        check(new int[]{5, 7, 7, 8, 8, 10}, 6, new int[]{-1, -1});
        check(new int[]{}, 0, new int[]{-1, -1});
        check(new int[]{1}, 1, new int[]{0, 0});
        check(new int[]{2, 2, 2, 2}, 2, new int[]{0, 3});
        check(new int[]{-5, -3, -3, 0}, -3, new int[]{1, 2});
        check(new int[]{1, 2, 3}, 4, new int[]{-1, -1});
        check(new int[]{1, 2, 3}, 0, new int[]{-1, -1});
        check(new int[]{1000000000, 1000000000}, 1000000000, new int[]{0, 1});
        check(new int[]{-1000000000, -1000000000}, -1000000000, new int[]{0, 1});
        int[] big = new int[100000];
        Arrays.fill(big, 50000, 100000, 7);
        check(big, 7, new int[]{50000, 99999});
        Random rnd = new Random(34);
        for (int t = 0; t < 200; t++) {
            int n = rnd.nextInt(20);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(11) - 5;
            Arrays.sort(a);
            int x = rnd.nextInt(15) - 7;
            check(a, x, brute(a, x));
        }
        System.out.println("All tests passed");
    }
}
