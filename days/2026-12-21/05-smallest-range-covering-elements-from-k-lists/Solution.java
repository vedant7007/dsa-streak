import java.util.*;

class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> x[0] - y[0]);
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < nums.size(); i++) {
            int v = nums.get(i).get(0);
            pq.offer(new int[]{v, i, 0});
            max = Math.max(max, v);
        }
        int[] ans = {pq.peek()[0], max};
        while (true) {
            int[] cur = pq.poll();
            if (max - cur[0] < ans[1] - ans[0]) {
                ans[0] = cur[0];
                ans[1] = max;
            }
            int i = cur[1], j = cur[2] + 1;
            if (j == nums.get(i).size()) break;
            int v = nums.get(i).get(j);
            pq.offer(new int[]{v, i, j});
            max = Math.max(max, v);
        }
        return ans;
    }
}
