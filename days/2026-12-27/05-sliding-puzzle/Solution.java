import java.util.*;

class Solution {
    public int slidingPuzzle(int[][] board) {
        int[][] nb = {{1, 3}, {0, 2, 4}, {1, 5}, {0, 4}, {1, 3, 5}, {2, 4}};
        StringBuilder sb = new StringBuilder();
        for (int[] row : board)
            for (int x : row) sb.append(x);
        String start = sb.toString(), target = "123450";
        Queue<String> q = new LinkedList<>();
        Set<String> vis = new HashSet<>();
        q.add(start);
        vis.add(start);
        int steps = 0;
        while (!q.isEmpty()) {
            int sz = q.size();
            for (int k = 0; k < sz; k++) {
                String cur = q.poll();
                if (cur.equals(target)) return steps;
                int z = cur.indexOf('0');
                for (int j : nb[z]) {
                    char[] c = cur.toCharArray();
                    c[z] = c[j];
                    c[j] = '0';
                    String nxt = new String(c);
                    if (vis.add(nxt)) q.add(nxt);
                }
            }
            steps++;
        }
        return -1;
    }
}
