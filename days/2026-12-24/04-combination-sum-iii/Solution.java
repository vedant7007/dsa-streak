import java.util.*;

class Solution {
    List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> combinationSum3(int k, int n) {
        go(1, k, n, new ArrayList<>());
        return res;
    }
    void go(int s, int k, int n, List<Integer> cur) {
        if (cur.size() == k) {
            if (n == 0) res.add(new ArrayList<>(cur));
            return;
        }
        for (int i = s; i <= 9 && i <= n; i++) {
            cur.add(i);
            go(i + 1, k, n - i, cur);
            cur.remove(cur.size() - 1);
        }
    }
}
