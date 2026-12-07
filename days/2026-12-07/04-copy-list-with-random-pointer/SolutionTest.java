import java.util.*;

public class SolutionTest {
    static void check(int[] vals, Integer[] rnd) {
        Node h = Support.build(vals, rnd);
        String before = Support.show(h);
        List<Node> orig = Support.nodes(h);
        Node cp = new Solution().copyRandomList(h);
        String after = Support.show(h);
        if (!before.equals(after)) throw new AssertionError("original list was modified: " + before + " -> " + after);
        String got = Support.show(cp);
        if (!got.equals(before)) throw new AssertionError("expected " + before + " got " + got);
        Set<Node> o = Collections.newSetFromMap(new IdentityHashMap<>());
        o.addAll(orig);
        for (Node c : Support.nodes(cp)) {
            if (o.contains(c)) throw new AssertionError("copy reuses an original node in " + before);
            if (c.random != null && o.contains(c.random)) throw new AssertionError("copy random points into original in " + before);
        }
    }

    public static void main(String[] args) {
        check(new int[]{7, 13, 11, 10, 1}, new Integer[]{null, 0, 4, 2, 0});
        check(new int[]{1, 2}, new Integer[]{1, 1});
        check(new int[]{3, 3, 3}, new Integer[]{null, 0, null});
        if (new Solution().copyRandomList(null) != null) throw new AssertionError("empty list should give null");
        check(new int[]{5}, new Integer[]{null});
        check(new int[]{5}, new Integer[]{0});
        check(new int[]{-10000, 10000}, new Integer[]{1, 0});
        Random r = new Random(11);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(30);
            int[] v = new int[n];
            Integer[] rr = new Integer[n];
            for (int i = 0; i < n; i++) {
                v[i] = r.nextInt(20001) - 10000;
                rr[i] = r.nextInt(4) == 0 ? null : r.nextInt(n);
            }
            check(v, rr);
        }
        int n = 1000;
        int[] v = new int[n];
        Integer[] rr = new Integer[n];
        for (int i = 0; i < n; i++) { v[i] = i; rr[i] = n - 1 - i; }
        check(v, rr);
        System.out.println("All tests passed");
    }
}
