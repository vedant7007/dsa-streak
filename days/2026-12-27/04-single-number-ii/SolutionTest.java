import java.util.*;

public class SolutionTest {
    static int brute(int[] a) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int x : a) m.merge(x, 1, Integer::sum);
        for (int k : m.keySet()) if (m.get(k) == 1) return k;
        throw new IllegalStateException();
    }
    static void check(int[] a, int exp) {
        int got = new Solution().singleNumber(a.clone());
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{2, 2, 3, 2}, 3);
        check(new int[]{0, 1, 0, 1, 0, 1, 99}, 99);
        check(new int[]{42}, 42);
        check(new int[]{-2, -2, 1, 1, -3, 1, -2}, -3);
        check(new int[]{Integer.MIN_VALUE, 5, 5, 5}, Integer.MIN_VALUE);
        check(new int[]{Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE}, Integer.MAX_VALUE);
        check(new int[]{0, 7, 7, 7}, 0);
        Random r = new Random(1227);
        for (int t = 0; t < 200; t++) {
            int k = r.nextInt(6);
            Set<Integer> used = new HashSet<>();
            List<Integer> l = new ArrayList<>();
            int single = r.nextInt(201) - 100;
            used.add(single);
            l.add(single);
            for (int i = 0; i < k; i++) {
                int v;
                do v = r.nextBoolean() ? r.nextInt() : r.nextInt(201) - 100; while (!used.add(v));
                l.add(v); l.add(v); l.add(v);
            }
            Collections.shuffle(l, r);
            int[] a = new int[l.size()];
            for (int i = 0; i < a.length; i++) a[i] = l.get(i);
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
