import java.util.*;

public class SolutionTest {
    static void check(Integer[] a, int exp) {
        int got = new Solution().sumOfLeftLeaves(Support.build(a));
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    static int brute(TreeNode root) {
        int s = 0;
        Deque<TreeNode> q = new ArrayDeque<>();
        if (root != null) q.add(root);
        while (!q.isEmpty()) {
            TreeNode c = q.poll();
            if (c.left != null) {
                if (c.left.left == null && c.left.right == null) s += c.left.val;
                else q.add(c.left);
            }
            if (c.right != null) q.add(c.right);
        }
        return s;
    }
    public static void main(String[] args) {
        check(new Integer[]{3,9,20,null,null,15,7}, 24);
        check(new Integer[]{1}, 0);
        check(new Integer[]{1,2}, 2);
        check(new Integer[]{1,null,2}, 0);
        check(new Integer[]{-5,-3,4,-1000,null,-2}, -1002);
        check(new Integer[]{1,2,3,4,5,6,7}, 10);
        Random r = new Random(404);
        for (int t = 0; t < 300; t++) {
            int n = 1 + r.nextInt(12);
            Integer[] a = new Integer[n];
            a[0] = r.nextInt(21) - 10;
            for (int i = 1; i < n; i++) a[i] = r.nextInt(4) == 0 ? null : r.nextInt(21) - 10;
            check(a, brute(Support.build(a)));
        }
        System.out.println("all tests passed");
    }
}
