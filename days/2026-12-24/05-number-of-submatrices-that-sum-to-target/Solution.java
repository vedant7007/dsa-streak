import java.util.*;

class Solution {
    public int numSubmatrixSumTarget(int[][] matrix, int target) {
        int n = matrix.length, m = matrix[0].length, ans = 0;
        int[][] pre = new int[n][m + 1];
        for (int i = 0; i < n; i++)
            for (int j = 0; j < m; j++) pre[i][j + 1] = pre[i][j] + matrix[i][j];
        Map<Integer, Integer> map = new HashMap<>();
        for (int c1 = 0; c1 < m; c1++) {
            for (int c2 = c1; c2 < m; c2++) {
                map.clear();
                map.put(0, 1);
                int sum = 0;
                for (int i = 0; i < n; i++) {
                    sum += pre[i][c2 + 1] - pre[i][c1];
                    ans += map.getOrDefault(sum - target, 0);
                    map.put(sum, map.getOrDefault(sum, 0) + 1);
                }
            }
        }
        return ans;
    }
}
