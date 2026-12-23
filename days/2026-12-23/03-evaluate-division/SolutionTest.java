import java.util.*;

public class SolutionTest {
    static List<List<String>> pairs(String... s) {
        List<List<String>> l = new ArrayList<>();
        for (int i = 0; i < s.length; i += 2) l.add(List.of(s[i], s[i + 1]));
        return l;
    }
    static void check(List<List<String>> eq, double[] v, List<List<String>> q, double[] exp) {
        double[] got = new Solution().calcEquation(eq, v, q);
        if (got.length != exp.length) throw new AssertionError("length mismatch");
        for (int i = 0; i < exp.length; i++)
            if (Math.abs(got[i] - exp[i]) > 1e-5 * Math.max(1, Math.abs(exp[i])))
                throw new AssertionError("query " + q.get(i) + " expected " + exp[i] + " got " + got[i]);
    }
    public static void main(String[] args) {
        check(pairs("a", "b", "b", "c"), new double[]{2.0, 3.0},
              pairs("a", "c", "b", "a", "a", "e", "a", "a", "x", "x"), new double[]{6.0, 0.5, -1.0, 1.0, -1.0});
        check(pairs("a", "b", "b", "c", "bc", "cd"), new double[]{1.5, 2.5, 5.0},
              pairs("a", "c", "c", "b", "bc", "cd", "cd", "bc"), new double[]{3.75, 0.4, 5.0, 0.2});
        check(pairs("a", "b"), new double[]{0.5},
              pairs("a", "b", "b", "a", "a", "c", "x", "y"), new double[]{0.5, 2.0, -1.0, -1.0});
        check(pairs("a", "b", "c", "d"), new double[]{2.0, 3.0},
              pairs("a", "d", "d", "c", "b", "b"), new double[]{-1.0, 1.0 / 3, 1.0});
        check(pairs("x1", "x2", "x2", "x3", "x3", "x4", "x4", "x5"), new double[]{20.0, 20.0, 20.0, 20.0},
              pairs("x1", "x5", "x5", "x1"), new double[]{160000.0, 1.0 / 160000});
        check(pairs("a", "a"), new double[]{1.0}, pairs("a", "a"), new double[]{1.0});
        Random r = new Random(399);
        for (int t = 0; t < 200; t++) {
            int n = 2 + r.nextInt(8);
            double[] w = new double[n];
            for (int i = 0; i < n; i++) w[i] = 0.5 + r.nextInt(8);
            int[] comp = new int[n];
            for (int i = 0; i < n; i++) comp[i] = i;
            List<List<String>> eq = new ArrayList<>();
            List<Double> vals = new ArrayList<>();
            int m = 1 + r.nextInt(n);
            for (int k = 0; k < m; k++) {
                int a = r.nextInt(n), b = r.nextInt(n);
                eq.add(List.of("v" + a, "v" + b));
                vals.add(w[a] / w[b]);
                int ca = comp[a], cb = comp[b];
                for (int i = 0; i < n; i++) if (comp[i] == cb) comp[i] = ca;
            }
            Set<Integer> known = new HashSet<>();
            for (List<String> e : eq) { known.add(Integer.parseInt(e.get(0).substring(1))); known.add(Integer.parseInt(e.get(1).substring(1))); }
            double[] v = new double[m];
            for (int i = 0; i < m; i++) v[i] = vals.get(i);
            List<List<String>> q = new ArrayList<>();
            int qs = 1 + r.nextInt(6);
            double[] exp = new double[qs];
            for (int k = 0; k < qs; k++) {
                int c = r.nextInt(n + 1), d = r.nextInt(n + 1);
                q.add(List.of("v" + c, "v" + d));
                if (!known.contains(c) || !known.contains(d) || comp[c] != comp[d]) exp[k] = -1.0;
                else exp[k] = w[c] / w[d];
            }
            check(eq, v, q, exp);
        }
        System.out.println("all tests passed");
    }
}
