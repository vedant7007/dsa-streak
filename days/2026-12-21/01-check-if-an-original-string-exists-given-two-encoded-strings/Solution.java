class Solution {
    String a, b;
    boolean[][][] seen;
    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        seen = new boolean[a.length() + 1][b.length() + 1][2000];
        return dfs(0, 0, 0);
    }
    boolean dfs(int i, int j, int d) {
        int n = a.length(), m = b.length();
        if (i == n && j == m) return d == 0;
        if (seen[i][j][d + 1000]) return false;
        seen[i][j][d + 1000] = true;
        if (d > 0) {
            if (j == m) return false;
            if (Character.isDigit(b.charAt(j))) {
                int v = 0;
                for (int k = j; k < m && Character.isDigit(b.charAt(k)); k++) {
                    v = v * 10 + b.charAt(k) - '0';
                    if (dfs(i, k + 1, d - v)) return true;
                }
                return false;
            }
            return dfs(i, j + 1, d - 1);
        }
        if (d < 0) {
            if (i == n) return false;
            if (Character.isDigit(a.charAt(i))) {
                int v = 0;
                for (int k = i; k < n && Character.isDigit(a.charAt(k)); k++) {
                    v = v * 10 + a.charAt(k) - '0';
                    if (dfs(k + 1, j, d + v)) return true;
                }
                return false;
            }
            return dfs(i + 1, j, d + 1);
        }
        if (i < n && Character.isDigit(a.charAt(i))) {
            int v = 0;
            for (int k = i; k < n && Character.isDigit(a.charAt(k)); k++) {
                v = v * 10 + a.charAt(k) - '0';
                if (dfs(k + 1, j, v)) return true;
            }
            return false;
        }
        if (j < m && Character.isDigit(b.charAt(j))) {
            int v = 0;
            for (int k = j; k < m && Character.isDigit(b.charAt(k)); k++) {
                v = v * 10 + b.charAt(k) - '0';
                if (dfs(i, k + 1, -v)) return true;
            }
            return false;
        }
        if (i < n && j < m && a.charAt(i) == b.charAt(j)) return dfs(i + 1, j + 1, 0);
        return false;
    }
}
