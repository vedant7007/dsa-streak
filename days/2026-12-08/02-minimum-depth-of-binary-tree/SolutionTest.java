import java.util.*;

public class SolutionTest {
    static int brute(TreeNode t) {
        if (t == null) return 0;
        if (t.left == null) return 1 + brute(t.right);
        if (t.right == null) return 1 + brute(t.left);
        return 1 + Math.min(brute(t.left), brute(t.right));
    }

    static void check(Integer[] a, int exp) {
        int got = new Solution().minDepth(Support.build(a));
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new Integer[]{3, 9, 20, null, null, 15, 7}, 2);
        check(new Integer[]{2, null, 3, null, 4, null, 5, null, 6}, 5);
        check(new Integer[]{}, 0);
        check(new Integer[]{1}, 1);
        check(new Integer[]{1, 2}, 2);
        check(new Integer[]{-1, -2, -3, -4}, 2);
        check(new Integer[]{1, 2, 3, 4, 5, 6, 7}, 3);
        Random rnd = new Random(11);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(15);
            Integer[] a = new Integer[n];
            a[0] = rnd.nextInt(10);
            for (int i = 1; i < n; i++) a[i] = rnd.nextInt(3) == 0 ? null : rnd.nextInt(10);
            TreeNode root = Support.build(a);
            int got = new Solution().minDepth(root);
            int exp = brute(root);
            if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
        }
        System.out.println("All tests passed");
    }
}
