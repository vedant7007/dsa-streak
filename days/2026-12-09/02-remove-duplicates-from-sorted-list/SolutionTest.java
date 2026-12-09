import java.util.*;

public class SolutionTest {
    static void check(int[] in, String name) {
        List<Integer> exp = new ArrayList<>();
        for (int x : in) if (exp.isEmpty() || exp.get(exp.size() - 1) != x) exp.add(x);
        List<Integer> got = Support.toList(new Solution().deleteDuplicates(Support.build(in)));
        if (!got.equals(exp)) throw new AssertionError(name + ": expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        List<Integer> g1 = Support.toList(new Solution().deleteDuplicates(Support.build(new int[]{1,1,2})));
        if (!g1.equals(Arrays.asList(1,2))) throw new AssertionError("ex1 got " + g1);
        List<Integer> g2 = Support.toList(new Solution().deleteDuplicates(Support.build(new int[]{1,1,2,3,3})));
        if (!g2.equals(Arrays.asList(1,2,3))) throw new AssertionError("ex2 got " + g2);
        check(new int[]{}, "empty");
        check(new int[]{5}, "single");
        check(new int[]{7,7,7,7}, "all same");
        check(new int[]{-100,-100,0,100,100}, "negatives and bounds");
        check(new int[]{1,2,3,4}, "no dups");
        Random r = new Random(3);
        for (int t = 0; t < 200; t++) {
            int n = r.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = r.nextInt(6) - 3;
            Arrays.sort(a);
            check(a, "random " + t);
        }
        System.out.println("All tests passed");
    }
}
