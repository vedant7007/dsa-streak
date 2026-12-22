import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) cnt[c - 'a']++;
        Arrays.sort(cnt);
        int ans = 0;
        for (int i = 0; i < 26 - k; i++) ans += cnt[i];
        return ans;
    }
}
