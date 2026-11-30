import java.util.*;

public class SolutionTest {
    static int bfs(TreeNode root) {
        if (root == null) return 0;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int d = 0;
        while (!q.isEmpty()) {
            d++;
            for (int s = q.size(); s > 0; s--) {
                TreeNode c = q.poll();
                if (c.left != null) q.add(c.left);
                if (c.right != null) q.add(c.right);
            }
        }
        return d;
    }

    static void check(Integer[] a, int exp) {
        int got = new Solution().maxDepth(Support.build(a));
        if (got != exp) throw new AssertionError("tree " + Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new Integer[]{3, 9, 20, null, null, 15, 7}, 3);
        check(new Integer[]{1, null, 2}, 2);
        check(new Integer[]{}, 0);
        check(new Integer[]{-100}, 1);
        check(new Integer[]{1, 1, 1, 1, null, null, 1, 1}, 4);
        Integer[] chain = new Integer[2 * 3000 - 1];
        for (int i = 0; i < chain.length; i++) chain[i] = i % 2 == 0 ? 1 : null;
        check(chain, 3000);
        Random r = new Random(5);
        for (int t = 0; t < 200; t++) {
            Integer[] a = new Integer[r.nextInt(16)];
            for (int i = 0; i < a.length; i++) a[i] = (i > 0 && r.nextInt(4) == 0) ? null : r.nextInt(201) - 100;
            TreeNode root = Support.build(a);
            int exp = bfs(root), got = new Solution().maxDepth(root);
            if (got != exp) throw new AssertionError("random " + Arrays.toString(a) + " expected " + exp + " got " + got);
        }
        System.out.println("all tests passed");
    }
}
