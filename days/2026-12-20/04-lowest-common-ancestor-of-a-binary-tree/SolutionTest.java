import java.util.*;

public class SolutionTest {
    static TreeNode brute(TreeNode root, TreeNode p, TreeNode q) {
        List<TreeNode> a = new ArrayList<>(), b = new ArrayList<>();
        Support.path(root, p, a); Support.path(root, q, b);
        TreeNode res = null;
        for (int i = 0; i < Math.min(a.size(), b.size()) && a.get(i) == b.get(i); i++) res = a.get(i);
        return res;
    }
    static void check(Integer[] arr, int pv, int qv, int exp) {
        TreeNode root = Support.build(arr);
        TreeNode got = new Solution().lowestCommonAncestor(root, Support.find(root, pv), Support.find(root, qv));
        if (got == null || got.val != exp) throw new AssertionError(Arrays.toString(arr) + " p=" + pv + " q=" + qv + " expected " + exp + " got " + (got == null ? "null" : got.val));
    }
    public static void main(String[] args) {
        Integer[] t1 = {3, 5, 1, 6, 2, 0, 8, null, null, 7, 4};
        check(t1, 5, 1, 3);
        check(t1, 5, 4, 5);
        check(new Integer[]{1, 2}, 1, 2, 1);
        check(new Integer[]{1, 2}, 2, 1, 1);
        check(t1, 7, 4, 2);
        check(t1, 6, 4, 5);
        check(t1, 7, 8, 3);
        check(new Integer[]{-1, 0, 3, -2, 4, null, null, 8}, 8, 4, 0);
        // skewed chain of 3000 nodes
        TreeNode root = new TreeNode(0), cur = root;
        for (int i = 1; i < 3000; i++) { cur.left = new TreeNode(i); cur = cur.left; }
        TreeNode got = new Solution().lowestCommonAncestor(root, Support.find(root, 1500), cur);
        if (got.val != 1500) throw new AssertionError("chain expected 1500 got " + got.val);
        Random r = new Random(5);
        for (int t = 0; t < 200; t++) {
            int n = 2 + r.nextInt(14);
            TreeNode[] nodes = new TreeNode[n];
            for (int i = 0; i < n; i++) nodes[i] = new TreeNode(i);
            for (int i = 1; i < n; i++) {
                while (true) {
                    TreeNode par = nodes[r.nextInt(i)];
                    if (r.nextBoolean()) { if (par.left == null) { par.left = nodes[i]; break; } }
                    else if (par.right == null) { par.right = nodes[i]; break; }
                }
            }
            int a = r.nextInt(n), b = r.nextInt(n);
            if (a == b) b = (a + 1) % n;
            TreeNode exp = brute(nodes[0], nodes[a], nodes[b]);
            TreeNode g = new Solution().lowestCommonAncestor(nodes[0], nodes[a], nodes[b]);
            if (g != exp) throw new AssertionError("random tree mismatch p=" + a + " q=" + b);
        }
        System.out.println("all tests passed");
    }
}
