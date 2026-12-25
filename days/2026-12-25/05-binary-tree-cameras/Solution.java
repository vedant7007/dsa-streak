class Solution {
    int ans = 0;
    public int minCameraCover(TreeNode root) {
        if (dfs(root) == 0) ans++;
        return ans;
    }
    int dfs(TreeNode node) {
        if (node == null) return 2;
        int l = dfs(node.left), r = dfs(node.right);
        if (l == 0 || r == 0) {
            ans++;
            return 1;
        }
        if (l == 1 || r == 1) return 2;
        return 0;
    }
}
