import java.util.*;

class Solution {
    Map<Integer, List<String>> memo = new HashMap<>();
    Set<String> set;
    String s;

    public List<String> wordBreak(String s, List<String> wordDict) {
        this.s = s;
        set = new HashSet<>(wordDict);
        return dfs(0);
    }

    List<String> dfs(int i) {
        if (memo.containsKey(i)) return memo.get(i);
        List<String> res = new ArrayList<>();
        if (i == s.length()) {
            res.add("");
            return res;
        }
        for (int j = i + 1; j <= s.length() && j - i <= 10; j++) {
            String w = s.substring(i, j);
            if (!set.contains(w)) continue;
            for (String rest : dfs(j)) res.add(rest.isEmpty() ? w : w + " " + rest);
        }
        memo.put(i, res);
        return res;
    }
}
