import java.util.*;

public class SolutionTest {
    static boolean mirror(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left);
    }

    static void check(Integer[] a, boolean exp) {
        boolean got = new Solution().isSymmetric(Support.build(a));
        if (got != exp) throw new AssertionError("tree " + Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new Integer[]{1, 2, 2, 3, 4, 4, 3}, true);
        check(new Integer[]{1, 2, 2, null, 3, null, 3}, false);
        check(new Integer[]{5}, true);
        check(new Integer[]{1, 2}, false);
        check(new Integer[]{1, 2, 3}, false);
        check(new Integer[]{-100, -5, -5, null, 7, 7, null}, true);
        check(new Integer[]{1, 2, 2, 2, null, 2}, false);
        Random r = new Random(7);
        int sym = 0;
        for (int t = 0; t < 200; t++) {
            Integer[] a = new Integer[1 + r.nextInt(15)];
            for (int i = 0; i < a.length; i++) a[i] = (i > 0 && r.nextInt(4) == 0) ? null : r.nextInt(2);
            TreeNode root = Support.build(a);
            boolean exp = mirror(root.left, root.right);
            if (exp) sym++;
            boolean got = new Solution().isSymmetric(root);
            if (got != exp) throw new AssertionError("random " + Arrays.toString(a) + " expected " + exp + " got " + got);
        }
        if (sym == 0) throw new AssertionError("random tests never produced a symmetric tree");
        System.out.println("all tests passed");
    }
}
