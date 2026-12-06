import java.util.*;

public class SolutionTest {
    static void sums(TreeNode t, int cur, Set<Integer> out) {
        if (t == null) return;
        cur += t.val;
        if (t.left == null && t.right == null) out.add(cur);
        sums(t.left, cur, out);
        sums(t.right, cur, out);
    }

    static boolean brute(Integer[] a, int k) {
        Set<Integer> s = new HashSet<>();
        sums(Support.build(a), 0, s);
        return s.contains(k);
    }

    static void check(Integer[] a, int k, boolean exp) {
        boolean got = new Solution().hasPathSum(Support.build(a), k);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " k=" + k + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new Integer[]{5, 4, 8, 11, null, 13, 4, 7, 2, null, null, null, 1}, 22, true);
        check(new Integer[]{1, 2, 3}, 5, false);
        check(new Integer[]{}, 0, false);
        check(new Integer[]{1}, 1, true);
        check(new Integer[]{1, 2}, 1, false);
        check(new Integer[]{-2, null, -3}, -5, true);
        check(new Integer[]{1, -2, -3, 1, 3, -2, null, -1}, -1, true);
        check(new Integer[]{0, 0, 0}, 0, true);
        Integer[] deep = new Integer[1 + 2 * 4999];
        deep[0] = 1;
        for (int i = 1; i < 5000; i++) { deep[2 * i - 1] = 1; deep[2 * i] = null; }
        check(deep, 5000, true);
        Random rnd = new Random(12);
        for (int t = 0; t < 200; t++) {
            int n = rnd.nextInt(15);
            Integer[] a = new Integer[n];
            for (int i = 0; i < n; i++) a[i] = (i > 0 && rnd.nextInt(3) == 0) ? null : rnd.nextInt(11) - 5;
            int k = rnd.nextInt(21) - 10;
            check(a, k, brute(a, k));
        }
        System.out.println("All tests passed");
    }
}
