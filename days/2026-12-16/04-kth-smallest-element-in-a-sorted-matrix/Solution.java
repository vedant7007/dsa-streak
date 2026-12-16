class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        long l = matrix[0][0], r = matrix[n - 1][n - 1];
        while (l < r) {
            long mid = l + (r - l) / 2;
            int cnt = 0, j = n - 1;
            for (int i = 0; i < n; i++) {
                while (j >= 0 && matrix[i][j] > mid) j--;
                cnt += j + 1;
            }
            if (cnt >= k) r = mid;
            else l = mid + 1;
        }
        return (int) l;
    }
}
