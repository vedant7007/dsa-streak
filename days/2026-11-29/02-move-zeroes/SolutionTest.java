import java.util.*;

public class SolutionTest {
    static int[] brute(int[] a) {
        int[] b = new int[a.length];
        int k = 0;
        for (int x : a) if (x != 0) b[k++] = x;
        return b;
    }

    static void check(int[] nums, int[] exp) {
        int[] in = nums.clone();
        new Solution().moveZeroes(nums);
        if (!Arrays.equals(nums, exp)) throw new AssertionError("input " + Arrays.toString(in) + " expected " + Arrays.toString(exp) + " got " + Arrays.toString(nums));
    }

    public static void main(String[] args) {
        check(new int[]{0, 1, 0, 3, 12}, new int[]{1, 3, 12, 0, 0});
        check(new int[]{0}, new int[]{0});
        check(new int[]{5}, new int[]{5});
        check(new int[]{1, 2, 3}, new int[]{1, 2, 3});
        check(new int[]{0, 0, 0}, new int[]{0, 0, 0});
        check(new int[]{-1, 0, Integer.MIN_VALUE, 0, Integer.MAX_VALUE}, new int[]{-1, Integer.MIN_VALUE, Integer.MAX_VALUE, 0, 0});
        int[] big = new int[10000];
        for (int i = 0; i < big.length; i++) big[i] = i % 2 == 0 ? 0 : i;
        check(big.clone(), brute(big));
        Random r = new Random(7);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + r.nextInt(10)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(3) == 0 ? 0 : r.nextInt(11) - 5;
            check(a.clone(), brute(a));
        }
        System.out.println("all tests passed");
    }
}
