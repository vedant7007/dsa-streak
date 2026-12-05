import java.util.*;

class Solution {
    List<List<String>> res = new ArrayList<>();
    boolean[][] dp;

    public List<List<String>> partition(String s) {
        int n = s.length();
        dp = new boolean[n][n];
        for (int i = n - 1; i >= 0; i--) {
            for (int j = i; j < n; j++) {
                dp[i][j] = s.charAt(i) == s.charAt(j) && (j - i < 2 || dp[i + 1][j - 1]);
            }
        }
        dfs(s, 0, new ArrayList<>());
        return res;
    }

    void dfs(String s, int i, List<String> cur) {
        if (i == s.length()) {
            res.add(new ArrayList<>(cur));
            return;
        }
        for (int j = i; j < s.length(); j++) {
            if (!dp[i][j]) continue;
            cur.add(s.substring(i, j + 1));
            dfs(s, j + 1, cur);
            cur.remove(cur.size() - 1);
        }
    }
}
