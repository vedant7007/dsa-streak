import java.util.*;

class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        int ans = 1;
        for (int i = 0; i < n; i++) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int j = i + 1; j < n; j++) {
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                if (dx == 0) dy = 1;
                else if (dy == 0) dx = 1;
                else {
                    if (dx < 0) {
                        dx = -dx;
                        dy = -dy;
                    }
                    int g = gcd(dx, Math.abs(dy));
                    dx /= g;
                    dy /= g;
                }
                int key = dx * 40001 + dy;
                int cnt = map.getOrDefault(key, 0) + 1;
                map.put(key, cnt);
                ans = Math.max(ans, cnt + 1);
            }
        }
        return ans;
    }

    int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
