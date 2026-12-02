import java.util.*;

public class SolutionTest {
    static List<List<Integer>> pl(int[][] a) {
        List<List<Integer>> r = new ArrayList<>();
        for (int[] x : a) r.add(Arrays.asList(x[0], x[1]));
        return r;
    }

    static String brute(String s, int[][] pairs) {
        Set<String> seen = new HashSet<>();
        Deque<String> q = new ArrayDeque<>();
        q.add(s); seen.add(s);
        String best = s;
        while (!q.isEmpty()) {
            String c = q.poll();
            if (c.compareTo(best) < 0) best = c;
            for (int[] e : pairs) {
                char[] a = c.toCharArray();
                char t = a[e[0]]; a[e[0]] = a[e[1]]; a[e[1]] = t;
                String nx = new String(a);
                if (seen.add(nx)) q.add(nx);
            }
        }
        return best;
    }

    static void check(String s, int[][] pairs, String exp) {
        String got = new Solution().smallestStringWithSwaps(s, pl(pairs));
        if (!got.equals(exp)) throw new AssertionError("s=" + s + " pairs=" + Arrays.deepToString(pairs) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check("dcab", new int[][]{{0, 3}, {1, 2}}, "bacd");
        check("dcab", new int[][]{{0, 3}, {1, 2}, {0, 2}}, "abcd");
        check("cba", new int[][]{{0, 1}, {1, 2}}, "abc");
        check("z", new int[][]{}, "z");
        check("dcba", new int[][]{}, "dcba");
        check("ba", new int[][]{{0, 1}, {1, 0}, {0, 1}}, "ab");
        check("aaab", new int[][]{{3, 3}, {0, 3}}, "aaab");
        int n = 100000;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) sb.append((char) ('z' - i % 26));
        int[][] chain = new int[n - 1][];
        for (int i = 0; i + 1 < n; i++) chain[i] = new int[]{i, i + 1};
        String big = new Solution().smallestStringWithSwaps(sb.toString(), pl(chain));
        for (int i = 1; i < n; i++) if (big.charAt(i) < big.charAt(i - 1)) throw new AssertionError("big chain not sorted at " + i);
        Random r = new Random(12);
        for (int t = 0; t < 200; t++) {
            int len = 1 + r.nextInt(6);
            char[] c = new char[len];
            for (int i = 0; i < len; i++) c[i] = (char) ('a' + r.nextInt(4));
            int m = r.nextInt(5);
            int[][] pairs = new int[m][];
            for (int i = 0; i < m; i++) pairs[i] = new int[]{r.nextInt(len), r.nextInt(len)};
            String s = new String(c);
            check(s, pairs, brute(s, pairs));
        }
        System.out.println("all tests passed");
    }
}
