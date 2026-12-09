class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] ok = new boolean[128][128];
        for (char[] m : mappings) ok[m[0]][m[1]] = true;
        int n = s.length(), m = sub.length();
        for (int i = 0; i + m <= n; i++) {
            int j = 0;
            while (j < m) {
                char a = sub.charAt(j), b = s.charAt(i + j);
                if (a != b && !ok[a][b]) break;
                j++;
            }
            if (j == m) return true;
        }
        return false;
    }
}
