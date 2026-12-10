import java.util.*;

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> position[b] - position[a]);
        int ans = 0;
        double max = 0;
        for (int i : idx) {
            double t = (double) (target - position[i]) / speed[i];
            if (t > max) {
                ans++;
                max = t;
            }
        }
        return ans;
    }
}
