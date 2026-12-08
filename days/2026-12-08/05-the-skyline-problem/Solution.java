import java.util.*;

class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        List<int[]> ev = new ArrayList<>();
        for (int[] b : buildings) {
            ev.add(new int[]{b[0], -b[2]});
            ev.add(new int[]{b[1], b[2]});
        }
        ev.sort((a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));
        TreeMap<Integer, Integer> map = new TreeMap<>();
        map.put(0, 1);
        int prev = 0;
        List<List<Integer>> res = new ArrayList<>();
        for (int[] e : ev) {
            if (e[1] < 0) {
                map.put(-e[1], map.getOrDefault(-e[1], 0) + 1);
            } else {
                int c = map.get(e[1]);
                if (c == 1) map.remove(e[1]);
                else map.put(e[1], c - 1);
            }
            int cur = map.lastKey();
            if (cur != prev) {
                res.add(Arrays.asList(e[0], cur));
                prev = cur;
            }
        }
        return res;
    }
}
