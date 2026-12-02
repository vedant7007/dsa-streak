import java.util.*;

public class SolutionTest {
    static List<String> norm(List<List<Integer>> x) {
        List<String> r = new ArrayList<>();
        for (List<Integer> l : x) {
            List<Integer> c = new ArrayList<>(l);
            Collections.sort(c);
            r.add(c.toString());
        }
        Collections.sort(r);
        return r;
    }

    static List<List<Integer>> brute(int[] a, int target) {
        Set<List<Integer>> set = new HashSet<>();
        int n = a.length;
        for (int m = 0; m < (1 << n); m++) {
            int s = 0;
            List<Integer> l = new ArrayList<>();
            for (int i = 0; i < n; i++) if ((m >> i & 1) == 1) { s += a[i]; l.add(a[i]); }
            if (s == target) { Collections.sort(l); set.add(l); }
        }
        return new ArrayList<>(set);
    }

    static void check(int[] a, int target, List<List<Integer>> exp) {
        int[] in = a.clone();
        List<String> got = norm(new Solution().combinationSum2(a, target)), e = norm(exp);
        if (!got.equals(e)) throw new AssertionError("candidates " + Arrays.toString(in) + " target " + target + " expected " + e + " got " + got);
    }

    static List<List<Integer>> L(int[]... xs) {
        List<List<Integer>> r = new ArrayList<>();
        for (int[] x : xs) { List<Integer> l = new ArrayList<>(); for (int v : x) l.add(v); r.add(l); }
        return r;
    }

    public static void main(String[] args) {
        check(new int[]{10, 1, 2, 7, 6, 1, 5}, 8, L(new int[]{1, 1, 6}, new int[]{1, 2, 5}, new int[]{1, 7}, new int[]{2, 6}));
        check(new int[]{2, 5, 2, 1, 2}, 5, L(new int[]{1, 2, 2}, new int[]{5}));
        check(new int[]{3}, 2, L());
        check(new int[]{2}, 2, L(new int[]{2}));
        check(new int[]{1, 1, 1, 1, 1}, 3, L(new int[]{1, 1, 1}));
        check(new int[]{50, 40}, 30, L());
        int[] ones = new int[100];
        Arrays.fill(ones, 1);
        check(ones, 30, onesList());
        Random r = new Random(9);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + r.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = 1 + r.nextInt(8);
            int target = 1 + r.nextInt(20);
            check(a, target, brute(a.clone(), target));
        }
        System.out.println("all tests passed");
    }

    static List<List<Integer>> onesList() {
        List<Integer> l = new ArrayList<>();
        for (int i = 0; i < 30; i++) l.add(1);
        List<List<Integer>> r = new ArrayList<>();
        r.add(l);
        return r;
    }
}
