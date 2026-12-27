import java.util.*;

public class SolutionTest {
    static Map<String, Integer> dist = new HashMap<>();
    static void buildDist() {
        int[][] nb = {{1, 3}, {0, 2, 4}, {1, 5}, {0, 4}, {1, 3, 5}, {2, 4}};
        ArrayDeque<String> q = new ArrayDeque<>();
        dist.put("123450", 0);
        q.add("123450");
        while (!q.isEmpty()) {
            String s = q.poll();
            int z = s.indexOf('0');
            for (int j : nb[z]) {
                char[] c = s.toCharArray();
                c[z] = c[j]; c[j] = '0';
                String t = new String(c);
                if (!dist.containsKey(t)) { dist.put(t, dist.get(s) + 1); q.add(t); }
            }
        }
    }
    static int[][] toBoard(String s) {
        int[][] b = new int[2][3];
        for (int i = 0; i < 6; i++) b[i / 3][i % 3] = s.charAt(i) - '0';
        return b;
    }
    static void check(int[][] b, int exp) {
        int got = new Solution().slidingPuzzle(new int[][]{b[0].clone(), b[1].clone()});
        if (got != exp) throw new AssertionError(Arrays.deepToString(b) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[][]{{1, 2, 3}, {4, 0, 5}}, 1);
        check(new int[][]{{1, 2, 3}, {5, 4, 0}}, -1);
        check(new int[][]{{4, 1, 2}, {5, 0, 3}}, 5);
        check(new int[][]{{1, 2, 3}, {4, 5, 0}}, 0);
        check(new int[][]{{3, 2, 4}, {1, 5, 0}}, 14);
        check(new int[][]{{2, 1, 3}, {4, 5, 0}}, -1);
        buildDist();
        if (dist.size() != 360) throw new AssertionError("reachable states should be 360, got " + dist.size());
        List<Character> p = new ArrayList<>(Arrays.asList('0', '1', '2', '3', '4', '5'));
        Random r = new Random(1227);
        for (int t = 0; t < 200; t++) {
            Collections.shuffle(p, r);
            StringBuilder sb = new StringBuilder();
            for (char c : p) sb.append(c);
            String s = sb.toString();
            check(toBoard(s), dist.getOrDefault(s, -1));
        }
        int max = 0;
        for (int v : dist.values()) max = Math.max(max, v);
        if (max != 21) throw new AssertionError("hardest solvable board should take 21, got " + max);
        System.out.println("all tests passed");
    }
}
