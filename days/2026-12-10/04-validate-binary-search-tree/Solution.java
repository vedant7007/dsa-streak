class Solution {
    public boolean isValidBST(TreeNode root) {
        return dfs(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    boolean dfs(TreeNode cur, long min, long max) {
        if (cur == null) return true;
        if (cur.val <= min || cur.val >= max) return false;
        return dfs(cur.left, min, cur.val) && dfs(cur.right, cur.val, max);
    }
}
