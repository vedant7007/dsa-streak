class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        int n = bloomDay.length;
        if ((long) m * k > n) return -1;
        int l = Integer.MAX_VALUE, r = 0;
        for (int x : bloomDay) {
            l = Math.min(l, x);
            r = Math.max(r, x);
        }
        while (l < r) {
            int mid = l + (r - l) / 2;
            if (can(bloomDay, m, k, mid)) r = mid;
            else l = mid + 1;
        }
        return l;
    }
    boolean can(int[] a, int m, int k, int day) {
        int cnt = 0, b = 0;
        for (int x : a) {
            if (x <= day) {
                cnt++;
                if (cnt == k) {
                    b++;
                    cnt = 0;
                }
            } else cnt = 0;
        }
        return b >= m;
    }
}
