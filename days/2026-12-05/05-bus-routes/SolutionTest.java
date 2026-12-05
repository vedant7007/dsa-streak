import java.util.*;

public class SolutionTest {
    static int brute(int[][] routes, int s, int t) {
        if (s == t) return 0;
        int n = routes.length;
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            for (int x : routes[i]) if (x == s) { dist[i] = 1; q.add(i); break; }
        }
        while (!q.isEmpty()) {
            int i = q.poll();
            for (int x : routes[i]) if (x == t) return dist[i];
            for (int j = 0; j < n; j++) {
                if (dist[j] != -1) continue;
                boolean share = false;
                for (int a : routes[i]) for (int b : routes[j]) if (a == b) share = true;
                if (share) { dist[j] = dist[i] + 1; q.add(j); }
            }
        }
        return -1;
    }

    static void check(int[][] r, int s, int t, int exp) {
        int got = new Solution().numBusesToDestination(r, s, t);
        if (got != exp) throw new AssertionError(Arrays.deepToString(r) + " s=" + s + " t=" + t + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 2, 7}, {3, 6, 7}}, 1, 6, 2);
        check(new int[][]{{7, 12}, {4, 5, 15}, {6}, {15, 19}, {9, 12, 13}}, 15, 12, -1);
        check(new int[][]{{1, 2}}, 5, 5, 0);
        check(new int[][]{{1, 2, 3}}, 1, 3, 1);
        check(new int[][]{{1, 2}, {3, 4}}, 1, 4, -1);
        check(new int[][]{{1, 2}}, 9, 1, -1);
        check(new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}}, 0, 4, 4);
        Random rnd = new Random(9);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(6);
            int[][] r = new int[n][];
            for (int i = 0; i < n; i++) {
                List<Integer> stops = new ArrayList<>();
                for (int x = 0; x < 10; x++) stops.add(x);
                Collections.shuffle(stops, rnd);
                int k = 1 + rnd.nextInt(4);
                r[i] = new int[k];
                for (int j = 0; j < k; j++) r[i][j] = stops.get(j);
            }
            int s = rnd.nextInt(11), tg = rnd.nextInt(11);
            check(r, s, tg, brute(r, s, tg));
        }
        System.out.println("All tests passed");
    }
}
