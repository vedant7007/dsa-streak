import java.util.*;

public class SolutionTest {
    static int down(TreeNode n, long need) {
        if (n == null) return 0;
        int c = (n.val == need) ? 1 : 0;
        return c + down(n.left, need - n.val) + down(n.right, need - n.val);
    }

    static int brute(TreeNode n, int t) {
        if (n == null) return 0;
        return down(n, t) + brute(n.left, t) + brute(n.right, t);
    }

    static void check(Integer[] a, int t, int exp) {
        int got = new Solution().pathSum(Support.build(a), t);
        if (got != exp) throw new AssertionError("tree=" + Arrays.toString(a) + " target=" + t + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new Integer[]{10, 5, -3, 3, 2, null, 11, 3, -2, null, 1}, 8, 3);
        check(new Integer[]{5, 4, 8, 11, null, 13, 4, 7, 2, null, null, 5, 1}, 22, 3);
        check(new Integer[]{}, 0, 0);
        check(new Integer[]{1}, 1, 1);
        check(new Integer[]{1}, 0, 0);
        check(new Integer[]{0, 0, 0}, 0, 5);
        check(new Integer[]{1000000000, 1000000000, null, 294967296, null, 1000000000, null, 1000000000, null, 1000000000}, 0, 0);
        check(new Integer[]{1, -1, 1, null, 1, -1}, 0, brute(Support.build(new Integer[]{1, -1, 1, null, 1, -1}), 0));
        Integer[] chain = new Integer[1999];
        for (int i = 0; i < chain.length; i++) chain[i] = (i % 2 == 0) ? 1 : null;
        TreeNode c = Support.build(chain);
        check(chain, 3, brute(c, 3));
        Random rnd = new Random(437);
        for (int it = 0; it < 200; it++) {
            int len = rnd.nextInt(25);
            Integer[] a = new Integer[len];
            for (int i = 0; i < len; i++) a[i] = (i > 0 && rnd.nextInt(5) == 0) ? null : rnd.nextInt(11) - 5;
            int t = rnd.nextInt(11) - 5;
            check(a, t, brute(Support.build(a), t));
        }
        System.out.println("all tests ok");
    }
}
