import java.util.*;

public class SolutionTest {
    static int brute(int[] a) {
        int best = 0;
        for (int i = 0; i < a.length; i++) for (int j = i; j < a.length; j++) best = Math.max(best, a[i] ^ a[j]);
        return best;
    }
    static void check(int[] a, int exp) {
        int got = new Solution().findMaximumXOR(a);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{3, 10, 5, 25, 2, 8}, 28);
        check(new int[]{14, 70, 53, 83, 49, 91, 36, 80, 92, 51, 66, 70}, 127);
        check(new int[]{0}, 0);
        check(new int[]{7, 7, 7}, 0);
        check(new int[]{Integer.MAX_VALUE, 0}, Integer.MAX_VALUE);
        check(new int[]{1 << 30, (1 << 30) - 1}, Integer.MAX_VALUE);
        int[] big = new int[200000];
        Random r = new Random(421);
        for (int i = 0; i < big.length; i++) big[i] = r.nextInt(Integer.MAX_VALUE);
        new Solution().findMaximumXOR(big);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(t % 2 == 0 ? 64 : Integer.MAX_VALUE);
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
