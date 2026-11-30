import java.util.*;

class Solution {
    String[] map = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
    List<String> res = new ArrayList<>();

    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) return res;
        dfs(digits, 0, new StringBuilder());
        return res;
    }

    void dfs(String s, int i, StringBuilder cur) {
        if (i == s.length()) {
            res.add(cur.toString());
            return;
        }
        for (char c : map[s.charAt(i) - '0'].toCharArray()) {
            cur.append(c);
            dfs(s, i + 1, cur);
            cur.deleteCharAt(cur.length() - 1);
        }
    }
}
