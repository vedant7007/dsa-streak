import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int n = s.length(), m = p.length();
        if (m > n) return res;
        int[] cnt = new int[26];
        for (char c : p.toCharArray()) cnt[c - 'a']++;
        int need = m;
        for (int r = 0; r < n; r++) {
            if (cnt[s.charAt(r) - 'a']-- > 0) need--;
            if (r >= m) {
                if (++cnt[s.charAt(r - m) - 'a'] > 0) need++;
            }
            if (need == 0) res.add(r - m + 1);
        }
        return res;
    }
}
