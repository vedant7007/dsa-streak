import java.util.*;

public class SolutionTest {
    static void check(int exp, int[] a, int k) {
        int got = new Solution().shortestSubarray(a, k);
        if (exp != got) throw new AssertionError(Arrays.toString(a) + " k=" + k + ": expected " + exp + " got " + got);
    }

    static int brute(int[] a, int k) {
        int best = -1;
        for (int i = 0; i < a.length; i++) {
            long s = 0;
            for (int j = i; j < a.length; j++) {
                s += a[j];
                if (s >= k && (best == -1 || j - i + 1 < best)) best = j - i + 1;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        check(1, new int[]{1}, 1);
        check(-1, new int[]{1, 2}, 4);
        check(3, new int[]{2, -1, 2}, 3);
        check(-1, new int[]{-5}, 1);
        check(1, new int[]{84, -37, 32, 40, 95}, 95);
        check(3, new int[]{84, -37, 32, 40, 95}, 167);
        check(2, new int[]{1, 1, 1, 1}, 2);
        int[] big = new int[100000];
        Arrays.fill(big, 100000);
        check(10000, big, 1000000000);
        Random rnd = new Random(9);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(10);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(21) - 10;
            int k = 1 + rnd.nextInt(25);
            check(brute(a, k), a, k);
        }
        System.out.println("all tests passed");
    }
}
