import java.util.*;

public class SolutionTest {
    static long brute(int[] nums) {
        int n = nums.length;
        int[] vals = {-100000, -1, 0, 1, 100000};
        long best = Long.MIN_VALUE;
        for (int k = 0; k < n; k++) {
            for (int v : vals) {
                int[] a = nums.clone();
                a[k] = v;
                for (int i = 0; i < n; i++)
                    for (int j = i + 1; j < n; j++)
                        for (int l = j + 1; l < n; l++)
                            best = Math.max(best, (long) a[i] * a[j] * a[l]);
            }
        }
        return best;
    }
    static void check(int[] nums, long exp) {
        long got = new Solution().maxProduct(nums.clone());
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(nums) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{-5, 7, 0}, 3500000L);
        check(new int[]{-4, -2, -1, -3}, 1200000L);
        check(new int[]{0, 10, 0}, 0L);
        check(new int[]{0, 0, 0}, 0L);
        check(new int[]{100000, -100000, 5}, 1000000000000000L);
        check(new int[]{1, 1, 1}, 100000L);
        check(new int[]{-3, -3, -3, -3}, 900000L);
        Random rnd = new Random(12);
        for (int t = 0; t < 200; t++) {
            int n = 3 + rnd.nextInt(5);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(21) - 10;
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
