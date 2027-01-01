import java.util.*;

class Solution {
    Map<Long, Integer> map;
    int cnt;

    public int pathSum(TreeNode root, int targetSum) {
        map = new HashMap<>();
        cnt = 0;
        map.put(0L, 1);
        dfs(root, 0, targetSum);
        return cnt;
    }

    void dfs(TreeNode node, long sum, int t) {
        if (node == null) return;
        sum += node.val;
        cnt += map.getOrDefault(sum - t, 0);
        map.put(sum, map.getOrDefault(sum, 0) + 1);
        dfs(node.left, sum, t);
        dfs(node.right, sum, t);
        map.put(sum, map.get(sum) - 1);
    }
}
