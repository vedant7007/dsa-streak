import java.util.*;

public class SolutionTest {
    static void check(int[][] pairs) {
        int[][] got = new Solution().validArrangement(deep(pairs));
        if (got.length != pairs.length) throw new AssertionError("wrong length for " + Arrays.deepToString(pairs));
        List<String> a = new ArrayList<>(), b = new ArrayList<>();
        for (int[] p : pairs) a.add(p[0] + "," + p[1]);
        for (int[] p : got) b.add(p[0] + "," + p[1]);
        Collections.sort(a);
        Collections.sort(b);
        if (!a.equals(b)) throw new AssertionError("not a permutation of input: " + Arrays.deepToString(got));
        for (int i = 1; i < got.length; i++)
            if (got[i - 1][1] != got[i][0]) throw new AssertionError("chain broken at " + i + ": " + Arrays.deepToString(got));
    }

    static int[][] deep(int[][] a) {
        int[][] r = new int[a.length][];
        for (int i = 0; i < a.length; i++) r[i] = a[i].clone();
        return r;
    }

    public static void main(String[] args) {
        check(new int[][]{{5, 1}, {4, 5}, {11, 9}, {9, 4}});
        check(new int[][]{{1, 3}, {3, 2}, {2, 1}});
        check(new int[][]{{1, 2}, {1, 3}, {2, 1}});
        check(new int[][]{{0, 1000000000}});
        check(new int[][]{{1, 2}, {2, 1}});
        check(new int[][]{{1, 2}, {2, 3}, {3, 1}, {1, 4}, {4, 5}, {5, 1}});
        check(new int[][]{{2, 1}, {1, 2}, {2, 3}});
        int big = 100000;
        int[][] line = new int[big][];
        for (int i = 0; i < big; i++) line[i] = new int[]{big - i, big - i - 1};
        check(line);
        Random rnd = new Random(6);
        for (int t = 0; t < 200; t++) {
            int v = 2 + rnd.nextInt(6), len = 1 + rnd.nextInt(15);
            Set<String> used = new HashSet<>();
            List<int[]> edges = new ArrayList<>();
            int cur = rnd.nextInt(v);
            for (int s = 0; s < len; s++) {
                List<Integer> opt = new ArrayList<>();
                for (int x = 0; x < v; x++) if (x != cur && !used.contains(cur + "," + x)) opt.add(x);
                if (opt.isEmpty()) break;
                int nx = opt.get(rnd.nextInt(opt.size()));
                used.add(cur + "," + nx);
                edges.add(new int[]{cur, nx});
                cur = nx;
            }
            Collections.shuffle(edges, rnd);
            check(edges.toArray(new int[0][]));
        }
        System.out.println("All tests passed");
    }
}
