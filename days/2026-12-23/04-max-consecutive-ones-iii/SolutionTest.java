import java.util.*;

public class SolutionTest {
    static int brute(int[] a, int k) {
        int best = 0;
        for (int i = 0; i < a.length; i++) {
            int z = 0;
            for (int j = i; j < a.length; j++) {
                if (a[j] == 0) z++;
                if (z > k) break;
                best = Math.max(best, j - i + 1);
            }
        }
        return best;
    }
    static void check(int[] a, int k, int exp) {
        int got = new Solution().longestOnes(a, k);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 1, 1, 0, 0, 0, 1, 1, 1, 1, 0}, 2, 6);
        check(new int[]{0, 0, 1, 1, 0, 0, 1, 1, 1, 0, 1, 1, 0, 0, 0, 1, 1, 1, 1}, 3, 10);
        check(new int[]{0}, 0, 0);
        check(new int[]{1}, 0, 1);
        check(new int[]{0, 0, 0}, 3, 3);
        check(new int[]{1, 0, 1, 0, 1}, 0, 1);
        int[] big = new int[100000];
        check(big, 100000, 100000);
        Random r = new Random(1004);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(25);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(2);
            int k = r.nextInt(n + 1);
            check(a, k, brute(a, k));
        }
        System.out.println("all tests passed");
    }
}
