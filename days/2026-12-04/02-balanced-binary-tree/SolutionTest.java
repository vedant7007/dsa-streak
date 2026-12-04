import java.util.*;

public class SolutionTest {
    static int height(TreeNode t) {
        return t == null ? 0 : 1 + Math.max(height(t.left), height(t.right));
    }

    static boolean brute(TreeNode t) {
        if (t == null) return true;
        return Math.abs(height(t.left) - height(t.right)) <= 1 && brute(t.left) && brute(t.right);
    }

    static void check(Integer[] a, boolean exp) {
        boolean got = new Solution().isBalanced(Support.build(a));
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new Integer[]{3, 9, 20, null, null, 15, 7}, true);
        check(new Integer[]{1, 2, 2, 3, 3, null, null, 4, 4}, false);
        check(new Integer[]{}, true);
        check(new Integer[]{1}, true);
        check(new Integer[]{1, 2, null, 3}, false);
        check(new Integer[]{1, 2, 2, 3, null, null, 3, 4, null, null, 4}, false);
        check(new Integer[]{-1, -2, -3, -4}, true);
        Random rnd = new Random(2);
        for (int t = 0; t < 200; t++) {
            int n = rnd.nextInt(15);
            Integer[] a = new Integer[n];
            for (int i = 0; i < n; i++) a[i] = (i > 0 && rnd.nextInt(3) == 0) ? null : rnd.nextInt(10);
            TreeNode root = Support.build(a);
            boolean got = new Solution().isBalanced(root);
            if (got != brute(root)) throw new AssertionError("random mismatch on " + Arrays.toString(a));
        }
        System.out.println("all tests passed");
    }
}
