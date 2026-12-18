import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode() {}
    TreeNode(int val) { this.val = val; }
    TreeNode(int val, TreeNode left, TreeNode right) { this.val = val; this.left = left; this.right = right; }
}

class Support {
    static void inorder(TreeNode t, List<Integer> out) {
        if (t == null) return;
        inorder(t.left, out);
        out.add(t.val);
        inorder(t.right, out);
    }
    // returns height, or -1 if not height-balanced
    static int balancedHeight(TreeNode t) {
        if (t == null) return 0;
        int a = balancedHeight(t.left), b = balancedHeight(t.right);
        if (a < 0 || b < 0 || Math.abs(a - b) > 1) return -1;
        return Math.max(a, b) + 1;
    }
}
