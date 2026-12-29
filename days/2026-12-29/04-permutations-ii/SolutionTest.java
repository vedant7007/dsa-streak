import java.util.*;

public class SolutionTest {
    static List<String> norm(List<List<Integer>> l) {
        List<String> r = new ArrayList<>();
        for (List<Integer> x : l) r.add(x.toString());
        Collections.sort(r);
        return r;
    }

    static void permAll(int[] a, int k, Set<List<Integer>> out) {
        if (k == a.length) {
            List<Integer> l = new ArrayList<>();
            for (int x : a) l.add(x);
            out.add(l);
            return;
        }
        for (int i = k; i < a.length; i++) {
            int t = a[k]; a[k] = a[i]; a[i] = t;
            permAll(a, k + 1, out);
            t = a[k]; a[k] = a[i]; a[i] = t;
        }
    }

    static void check(int[] nums) {
        Set<List<Integer>> s = new HashSet<>();
        permAll(nums.clone(), 0, s);
        List<String> exp = norm(new ArrayList<>(s));
        List<List<Integer>> got = new Solution().permuteUnique(nums.clone());
        List<String> g = norm(got);
        if (!exp.equals(g)) throw new AssertionError(Arrays.toString(nums) + ": expected " + exp + " got " + g);
    }

    public static void main(String[] args) {
        List<String> e1 = Arrays.asList("[1, 1, 2]", "[1, 2, 1]", "[2, 1, 1]");
        if (!norm(new Solution().permuteUnique(new int[]{1, 1, 2})).equals(e1)) throw new AssertionError("ex1");
        List<List<Integer>> r2 = new Solution().permuteUnique(new int[]{1, 2, 3});
        if (r2.size() != 6) throw new AssertionError("ex2 size " + r2.size());
        check(new int[]{1, 2, 3});
        check(new int[]{5});
        check(new int[]{2, 2, 2, 2});
        check(new int[]{-1, 0, -1, 10});
        check(new int[]{1, 1, 2, 2, 3, 3, 4, 4});
        if (new Solution().permuteUnique(new int[]{1, 2, 3, 4, 5, 6, 7, 8}).size() != 40320) throw new AssertionError("8 distinct");
        Random rnd = new Random(11);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(6);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(4) - 2;
            check(a);
        }
        System.out.println("all tests passed");
    }
}
