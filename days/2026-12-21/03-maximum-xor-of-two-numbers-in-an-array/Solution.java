class Solution {
    int[][] t;
    int cnt = 1;
    public int findMaximumXOR(int[] nums) {
        t = new int[nums.length * 31 + 1][2];
        int ans = 0;
        for (int x : nums) {
            insert(x);
            ans = Math.max(ans, query(x));
        }
        return ans;
    }
    void insert(int x) {
        int cur = 0;
        for (int b = 30; b >= 0; b--) {
            int c = (x >> b) & 1;
            if (t[cur][c] == 0) t[cur][c] = cnt++;
            cur = t[cur][c];
        }
    }
    int query(int x) {
        int cur = 0, res = 0;
        for (int b = 30; b >= 0; b--) {
            int c = (x >> b) & 1;
            if (t[cur][1 - c] != 0) {
                res |= 1 << b;
                cur = t[cur][1 - c];
            } else {
                cur = t[cur][c];
            }
        }
        return res;
    }
}
