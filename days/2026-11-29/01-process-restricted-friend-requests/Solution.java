class Solution {
    int[] p;

    int find(int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        boolean[] ans = new boolean[requests.length];
        for (int j = 0; j < requests.length; j++) {
            int a = find(requests[j][0]), b = find(requests[j][1]);
            if (a == b) {
                ans[j] = true;
                continue;
            }
            boolean ok = true;
            for (int[] r : restrictions) {
                int x = find(r[0]), y = find(r[1]);
                if ((x == a && y == b) || (x == b && y == a)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                p[a] = b;
                ans[j] = true;
            }
        }
        return ans;
    }
}
