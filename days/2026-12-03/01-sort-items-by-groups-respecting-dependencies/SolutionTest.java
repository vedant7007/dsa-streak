import java.util.*;

public class SolutionTest {
    static List<List<Integer>> lists(int[][] a) {
        List<List<Integer>> res = new ArrayList<>();
        for (int[] r : a) {
            List<Integer> l = new ArrayList<>();
            for (int x : r) l.add(x);
            res.add(l);
        }
        return res;
    }

    static boolean valid(int n, int[] group, int[][] before, int[] out) {
        if (out.length != n) return false;
        int[] pos = new int[n];
        Arrays.fill(pos, -1);
        for (int i = 0; i < n; i++) {
            if (out[i] < 0 || out[i] >= n || pos[out[i]] != -1) return false;
            pos[out[i]] = i;
        }
        for (int i = 0; i < n; i++) for (int p : before[i]) if (pos[p] > pos[i]) return false;
        Set<Integer> done = new HashSet<>();
        for (int i = 0; i < n; i++) {
            int g = group[out[i]];
            if (g == -1) continue;
            if (i > 0 && group[out[i - 1]] == g) continue;
            if (!done.add(g)) return false;
        }
        return true;
    }

    static boolean brute(int n, int[] group, int[][] before) {
        int[] perm = new int[n];
        for (int i = 0; i < n; i++) perm[i] = i;
        return permute(perm, 0, n, group, before);
    }

    static boolean permute(int[] a, int k, int n, int[] group, int[][] before) {
        if (k == n) return valid(n, group, before, a);
        for (int i = k; i < n; i++) {
            int t = a[k]; a[k] = a[i]; a[i] = t;
            if (permute(a, k + 1, n, group, before)) { t = a[k]; a[k] = a[i]; a[i] = t; return true; }
            t = a[k]; a[k] = a[i]; a[i] = t;
        }
        return false;
    }

    static void check(int n, int m, int[] group, int[][] before, boolean possible) {
        int[] out = new Solution().sortItems(n, m, group.clone(), lists(before));
        if (possible && !valid(n, group, before, out))
            throw new AssertionError("n=" + n + " group=" + Arrays.toString(group) + " before=" + Arrays.deepToString(before) + " invalid answer " + Arrays.toString(out));
        if (!possible && out.length != 0)
            throw new AssertionError("n=" + n + " group=" + Arrays.toString(group) + " before=" + Arrays.deepToString(before) + " expected [] got " + Arrays.toString(out));
    }

    public static void main(String[] args) {
        int[] g = {-1, -1, 1, 0, 0, 1, 0, -1};
        check(8, 2, g, new int[][]{{}, {6}, {5}, {6}, {3, 6}, {}, {}, {}}, true);
        check(8, 2, g, new int[][]{{}, {6}, {5}, {6}, {3}, {}, {4}, {}}, false);
        check(1, 1, new int[]{-1}, new int[][]{{}}, true);
        check(1, 1, new int[]{0}, new int[][]{{}}, true);
        check(3, 1, new int[]{0, -1, 0}, new int[][]{{}, {0}, {1}}, false);
        check(3, 2, new int[]{0, 1, 0}, new int[][]{{}, {}, {}}, true);
        check(2, 1, new int[]{-1, -1}, new int[][]{{1}, {0}}, false);
        int n = 30000;
        int[] bg = new int[n];
        int[][] bb = new int[n][];
        for (int i = 0; i < n; i++) { bg[i] = i % 3 == 0 ? -1 : i % 100; bb[i] = i == 0 ? new int[0] : new int[]{i - 1}; }
        int[] out = new Solution().sortItems(n, 100, bg.clone(), lists(bb));
        if (out.length != 0) throw new AssertionError("big chain should be impossible since groups interleave");
        for (int i = 0; i < n; i++) bg[i] = i / 300;
        check(n, 100, bg, bb, true);
        Random r = new Random(1203);
        for (int t = 0; t < 200; t++) {
            int k = 1 + r.nextInt(6), mm = 1 + r.nextInt(k);
            int[] gr = new int[k];
            for (int i = 0; i < k; i++) gr[i] = r.nextInt(mm + 1) - 1;
            int[][] bf = new int[k][];
            for (int i = 0; i < k; i++) {
                List<Integer> l = new ArrayList<>();
                for (int j = 0; j < k; j++) if (j != i && r.nextInt(5) == 0) l.add(j);
                bf[i] = l.stream().mapToInt(x -> x).toArray();
            }
            check(k, mm, gr, bf, brute(k, gr, bf));
        }
        System.out.println("all tests passed");
    }
}
