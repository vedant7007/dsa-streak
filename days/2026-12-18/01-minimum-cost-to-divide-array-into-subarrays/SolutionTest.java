import java.util.*;

public class SolutionTest {
    static long brute(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long best = Long.MAX_VALUE;
        for (int mask = 0; mask < (1 << (n - 1)); mask++) {
            long total = 0, pre = 0, cs = 0;
            int idx = 1;
            for (int i = 0; i < n; i++) {
                pre += nums[i];
                cs += cost[i];
                if (i == n - 1 || (mask >> i & 1) == 1) {
                    total += (pre + (long) k * idx) * cs;
                    cs = 0;
                    idx++;
                }
            }
            best = Math.min(best, total);
        }
        return best;
    }
    static void check(int[] nums, int[] cost, int k, long exp) {
        long got = new Solution().minimumCost(nums, cost, k);
        if (got != exp) throw new AssertionError("nums=" + Arrays.toString(nums) + " cost=" + Arrays.toString(cost) + " k=" + k + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{3, 1, 4}, new int[]{4, 6, 6}, 1, 110);
        check(new int[]{4, 8, 5, 1, 14, 2, 2, 12, 1}, new int[]{7, 2, 8, 4, 2, 2, 1, 1, 2}, 7, 985);
        check(new int[]{5}, new int[]{3}, 2, (5 + 2) * 3);
        check(new int[]{1, 1}, new int[]{1, 1}, 1, brute(new int[]{1, 1}, new int[]{1, 1}, 1));
        check(new int[]{2, 2, 2, 2}, new int[]{2, 2, 2, 2}, 1000, brute(new int[]{2, 2, 2, 2}, new int[]{2, 2, 2, 2}, 1000));
        int n = 1000;
        int[] a = new int[n], c = new int[n];
        Arrays.fill(a, 1000);
        Arrays.fill(c, 1000);
        long got = new Solution().minimumCost(a, c, 1000);
        if (got <= 0) throw new AssertionError("overflow on max input: " + got);
        Random rnd = new Random(1218);
        for (int t = 0; t < 200; t++) {
            int m = 1 + rnd.nextInt(9);
            int[] x = new int[m], y = new int[m];
            for (int i = 0; i < m; i++) { x[i] = 1 + rnd.nextInt(20); y[i] = 1 + rnd.nextInt(20); }
            int k = 1 + rnd.nextInt(30);
            check(x, y, k, brute(x, y, k));
        }
        System.out.println("all tests ok");
    }
}
