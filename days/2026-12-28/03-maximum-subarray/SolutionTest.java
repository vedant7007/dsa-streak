import java.util.*;

public class SolutionTest {
    static void check(int[] a, int exp) {
        int got = new Solution().maxSubArray(a.clone());
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    static int brute(int[] a) {
        int best = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            int s = 0;
            for (int j = i; j < a.length; j++) { s += a[j]; best = Math.max(best, s); }
        }
        return best;
    }
    public static void main(String[] args) {
        check(new int[]{-2,1,-3,4,-1,2,1,-5,4}, 6);
        check(new int[]{1}, 1);
        check(new int[]{5,4,-1,7,8}, 23);
        check(new int[]{-10000}, -10000);
        check(new int[]{-3,-1,-2}, -1);
        check(new int[]{0,0,0}, 0);
        int[] big = new int[100000];
        Arrays.fill(big, 10000);
        check(big, 1000000000);
        Random r = new Random(53);
        for (int t = 0; t < 300; t++) {
            int n = 1 + r.nextInt(15);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(21) - 10;
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
