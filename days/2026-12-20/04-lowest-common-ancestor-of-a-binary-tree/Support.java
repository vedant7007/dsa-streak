import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int x) { val = x; }
}

class Support {
    // builds a tree from LeetCode level-order array (null = missing)
    static TreeNode build(Integer[] a) {
        if (a.length == 0 || a[0] == null) return null;
        TreeNode root = new TreeNode(a[0]);
        ArrayDeque<TreeNode> q = new ArrayDeque<>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < a.length) {
            TreeNode c = q.poll();
            if (i < a.length && a[i] != null) { c.left = new TreeNode(a[i]); q.add(c.left); }
            i++;
            if (i < a.length && a[i] != null) { c.right = new TreeNode(a[i]); q.add(c.right); }
            i++;
        }
        return root;
    }
    static TreeNode find(TreeNode t, int v) {
        if (t == null) return null;
        if (t.val == v) return t;
        TreeNode l = find(t.left, v);
        return l != null ? l : find(t.right, v);
    }
    static boolean path(TreeNode t, TreeNode x, List<TreeNode> out) {
        if (t == null) return false;
        out.add(t);
        if (t == x || path(t.left, x, out) || path(t.right, x, out)) return true;
        out.remove(out.size() - 1);
        return false;
    }
}
