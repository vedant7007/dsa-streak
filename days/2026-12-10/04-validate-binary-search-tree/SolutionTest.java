import java.util.*;

public class SolutionTest {
    static void inorder(TreeNode t, List<Integer> out) {
        if (t == null) return;
        inorder(t.left, out);
        out.add(t.val);
        inorder(t.right, out);
    }

    static boolean brute(TreeNode t) {
        List<Integer> a = new ArrayList<>();
        inorder(t, a);
        for (int i = 1; i < a.size(); i++) if (a.get(i - 1) >= a.get(i)) return false;
        return true;
    }

    static void check(Integer[] a, boolean exp) {
        boolean got = new Solution().isValidBST(Support.build(a));
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new Integer[]{2, 1, 3}, true);
        check(new Integer[]{5, 1, 4, null, null, 3, 6}, false);
        check(new Integer[]{1}, true);
        check(new Integer[]{2, 2, 2}, false);
        check(new Integer[]{5, 4, 6, null, null, 3, 7}, false);
        check(new Integer[]{Integer.MAX_VALUE}, true);
        check(new Integer[]{Integer.MIN_VALUE, null, Integer.MAX_VALUE}, true);
        check(new Integer[]{-1, -2, 0}, true);
        check(new Integer[]{1, null, 1}, false);
        Random rnd = new Random(13);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(12);
            Integer[] a = new Integer[n];
            a[0] = rnd.nextInt(10);
            for (int i = 1; i < n; i++) a[i] = rnd.nextInt(3) == 0 ? null : rnd.nextInt(10);
            TreeNode root = Support.build(a);
            boolean exp = brute(root);
            boolean got = new Solution().isValidBST(root);
            if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
        }
        Random r2 = new Random(17);
        for (int t = 0; t < 200; t++) {
            TreeNode root = null;
            int n = 1 + r2.nextInt(12);
            for (int i = 0; i < n; i++) root = ins(root, r2.nextInt(50) - 25);
            if (!new Solution().isValidBST(root)) throw new AssertionError("real BST rejected");
        }
        System.out.println("all tests passed");
    }

    static TreeNode ins(TreeNode t, int v) {
        if (t == null) return new TreeNode(v);
        if (v < t.val) t.left = ins(t.left, v);
        else if (v > t.val) t.right = ins(t.right, v);
        return t;
    }
}
