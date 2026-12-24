import java.util.*;

public class SolutionTest {
    static int brute(int[] a, int m, int k) {
        TreeSet<Integer> days = new TreeSet<>();
        for (int x : a) days.add(x);
        for (int d : days) {
            int b = 0;
            for (int i = 0; i + k <= a.length; ) {
                boolean ok = true;
                for (int j = i; j < i + k; j++) if (a[j] > d) ok = false;
                if (ok) { b++; i += k; } else i++;
            }
            if (b >= m) return d;
        }
        return -1;
    }
    static void check(int[] a, int m, int k, int exp) {
        int got = new Solution().minDays(a, m, k);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " m=" + m + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 10, 3, 10, 2}, 3, 1, 3);
        check(new int[]{1, 10, 3, 10, 2}, 3, 2, -1);
        check(new int[]{7, 7, 7, 7, 12, 7, 7}, 2, 3, 12);
        check(new int[]{5}, 1, 1, 5);
        check(new int[]{1000000000, 1000000000}, 1, 1, 1000000000);
        check(new int[]{1, 2, 3}, 1000000, 100000, -1);
        check(new int[]{4, 4, 4}, 1, 3, 4);
        int[] big = new int[100000];
        Arrays.fill(big, 1000000000);
        check(big, 100000, 1, 1000000000);
        Random r = new Random(1482);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = 1 + r.nextInt(15);
            int m = 1 + r.nextInt(5), k = 1 + r.nextInt(n);
            check(a, m, k, brute(a, m, k));
        }
        System.out.println("all tests passed");
    }
}
