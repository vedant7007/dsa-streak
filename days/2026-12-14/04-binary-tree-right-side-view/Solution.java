import java.util.*;

class Solution {
    List<Integer> res = new ArrayList<>();
    public List<Integer> rightSideView(TreeNode root) {
        dfs(root, 0);
        return res;
    }
    void dfs(TreeNode node, int d) {
        if (node == null) return;
        if (d == res.size()) res.add(node.val);
        dfs(node.right, d + 1);
        dfs(node.left, d + 1);
    }
}
