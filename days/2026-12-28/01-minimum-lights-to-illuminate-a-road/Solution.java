class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] d = new int[n + 1];
        for (int i = 0; i < n; i++) {
            if (lights[i] == 0) continue;
            int l = Math.max(0, i - lights[i]), r = Math.min(n - 1, i + lights[i]);
            d[l]++;
            d[r + 1]--;
        }
        boolean[] lit = new boolean[n];
        int cur = 0;
        for (int i = 0; i < n; i++) {
            cur += d[i];
            lit[i] = cur > 0;
        }
        int ans = 0, i = 0;
        while (i < n) {
            if (lit[i]) {
                i++;
            } else {
                ans++;
                i += 3;
            }
        }
        return ans;
    }
}
