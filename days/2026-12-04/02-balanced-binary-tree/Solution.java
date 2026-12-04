class Solution {
    public boolean isBalanced(TreeNode root) {
        return h(root) != -1;
    }

    int h(TreeNode node) {
        if (node == null) return 0;
        int l = h(node.left);
        if (l == -1) return -1;
        int r = h(node.right);
        if (r == -1 || Math.abs(l - r) > 1) return -1;
        return Math.max(l, r) + 1;
    }
}
