import java.util.*;

class Solution {
    List<String> res = new ArrayList<>();

    public List<String> restoreIpAddresses(String s) {
        dfs(s, 0, 0, "");
        return res;
    }

    void dfs(String s, int i, int parts, String cur) {
        if (parts == 4) {
            if (i == s.length()) res.add(cur.substring(1));
            return;
        }
        for (int len = 1; len <= 3 && i + len <= s.length(); len++) {
            String t = s.substring(i, i + len);
            if (t.length() > 1 && t.charAt(0) == '0') break;
            if (Integer.parseInt(t) > 255) break;
            dfs(s, i + len, parts + 1, cur + "." + t);
        }
    }
}
