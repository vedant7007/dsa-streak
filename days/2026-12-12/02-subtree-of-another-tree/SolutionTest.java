import java.util.*;

public class SolutionTest {
    static String ser(TreeNode t) {
        if (t == null) return "#";
        return "(" + t.val + "," + ser(t.left) + "," + ser(t.right) + ")";
    }
    static boolean brute(TreeNode root, String target) {
        if (root == null) return false;
        return ser(root).equals(target) || brute(root.left, target) || brute(root.right, target);
    }
    static TreeNode rand(Random rnd, int depth) {
        if (depth == 0 || rnd.nextInt(4) == 0) return null;
        TreeNode t = new TreeNode(rnd.nextInt(3));
        t.left = rand(rnd, depth - 1);
        t.right = rand(rnd, depth - 1);
        return t;
    }
    static void check(Integer[] a, Integer[] b, boolean exp) {
        boolean got = new Solution().isSubtree(Support.build(a), Support.build(b));
        if (got != exp) throw new AssertionError("root=" + Arrays.toString(a) + " sub=" + Arrays.toString(b) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new Integer[]{3, 4, 5, 1, 2}, new Integer[]{4, 1, 2}, true);
        check(new Integer[]{3, 4, 5, 1, 2, null, null, null, null, 0}, new Integer[]{4, 1, 2}, false);
        check(new Integer[]{1}, new Integer[]{1}, true);
        check(new Integer[]{1}, new Integer[]{2}, false);
        check(new Integer[]{1, 1}, new Integer[]{1}, true);
        check(new Integer[]{-5, null, -5}, new Integer[]{-5, -5}, false);
        check(new Integer[]{3, 4, 5, 1, 2}, new Integer[]{3, 4, 5, 1, 2}, true);
        Random rnd = new Random(7);
        int done = 0;
        while (done < 200) {
            TreeNode r = rand(rnd, 5), s = rand(rnd, 3);
            if (r == null || s == null) continue;
            boolean exp = brute(r, ser(s));
            boolean got = new Solution().isSubtree(r, s);
            if (got != exp) throw new AssertionError("random root=" + ser(r) + " sub=" + ser(s) + " expected " + exp + " got " + got);
            done++;
        }
        System.out.println("all tests passed");
    }
}
