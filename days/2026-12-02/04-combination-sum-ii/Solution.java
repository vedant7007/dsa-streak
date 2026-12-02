import java.util.*;

class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        dfs(candidates, 0, target, new ArrayList<>());
        return res;
    }

    void dfs(int[] a, int start, int rem, List<Integer> cur) {
        if (rem == 0) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = start; i < a.length; i++) {
            if (i > start && a[i] == a[i - 1]) continue;
            if (a[i] > rem) break;
            cur.add(a[i]);
            dfs(a, i + 1, rem - a[i], cur);
            cur.remove(cur.size() - 1);
        }
    }
}
