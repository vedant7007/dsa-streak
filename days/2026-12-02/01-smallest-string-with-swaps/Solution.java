import java.util.*;

class Solution {
    int[] p;

    int find(int x) {
        while (p[x] != x) {
            p[x] = p[p[x]];
            x = p[x];
        }
        return x;
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        p = new int[n];
        for (int i = 0; i < n; i++) p[i] = i;
        for (List<Integer> e : pairs) {
            int a = find(e.get(0)), b = find(e.get(1));
            if (a != b) p[a] = b;
        }
        int[][] cnt = new int[n][];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            if (cnt[r] == null) cnt[r] = new int[26];
            cnt[r][s.charAt(i) - 'a']++;
        }
        int[] ptr = new int[n];
        char[] res = new char[n];
        for (int i = 0; i < n; i++) {
            int r = find(i);
            while (cnt[r][ptr[r]] == 0) ptr[r]++;
            res[i] = (char) ('a' + ptr[r]);
            cnt[r][ptr[r]]--;
        }
        return new String(res);
    }
}
