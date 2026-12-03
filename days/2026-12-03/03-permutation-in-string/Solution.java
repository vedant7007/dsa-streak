class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if (n > m) return false;
        int[] cnt = new int[26];
        for (int i = 0; i < n; i++) {
            cnt[s1.charAt(i) - 'a']++;
            cnt[s2.charAt(i) - 'a']--;
        }
        int diff = 0;
        for (int c : cnt) if (c != 0) diff++;
        if (diff == 0) return true;
        for (int r = n; r < m; r++) {
            int a = s2.charAt(r) - 'a';
            if (cnt[a] == 0) diff++;
            cnt[a]--;
            if (cnt[a] == 0) diff--;
            int b = s2.charAt(r - n) - 'a';
            if (cnt[b] == 0) diff++;
            cnt[b]++;
            if (cnt[b] == 0) diff--;
            if (diff == 0) return true;
        }
        return false;
    }
}
