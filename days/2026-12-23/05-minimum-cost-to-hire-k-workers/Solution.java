import java.util.*;

class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        double[][] w = new double[n][2];
        for (int i = 0; i < n; i++) {
            w[i][0] = (double) wage[i] / quality[i];
            w[i][1] = quality[i];
        }
        Arrays.sort(w, (a, b) -> Double.compare(a[0], b[0]));
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        int sum = 0;
        double ans = Double.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            int q = (int) w[i][1];
            pq.add(q);
            sum += q;
            if (pq.size() > k) sum -= pq.poll();
            if (pq.size() == k) ans = Math.min(ans, sum * w[i][0]);
        }
        return ans;
    }
}
