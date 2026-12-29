class Solution {
    public int totalFruit(int[] fruits) {
        int n = fruits.length;
        int[] cnt = new int[n];
        int l = 0, types = 0, ans = 0;
        for (int r = 0; r < n; r++) {
            if (cnt[fruits[r]]++ == 0) types++;
            while (types > 2) {
                if (--cnt[fruits[l]] == 0) types--;
                l++;
            }
            ans = Math.max(ans, r - l + 1);
        }
        return ans;
    }
}
