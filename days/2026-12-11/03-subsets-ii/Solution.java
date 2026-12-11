import java.util.*;

class Solution {
    List<List<Integer>> res = new ArrayList<>();

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        go(nums, 0, new ArrayList<>());
        return res;
    }

    void go(int[] a, int st, List<Integer> cur) {
        res.add(new ArrayList<>(cur));
        for (int i = st; i < a.length; i++) {
            if (i > st && a[i] == a[i - 1]) continue;
            cur.add(a[i]);
            go(a, i + 1, cur);
            cur.remove(cur.size() - 1);
        }
    }
}
