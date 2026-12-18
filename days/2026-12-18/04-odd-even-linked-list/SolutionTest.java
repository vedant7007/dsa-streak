import java.util.*;

public class SolutionTest {
    static List<Integer> brute(int[] a) {
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < a.length; i += 2) res.add(a[i]);
        for (int i = 1; i < a.length; i += 2) res.add(a[i]);
        return res;
    }
    static void check(int[] a, int[] exp) {
        List<Integer> e = new ArrayList<>();
        for (int x : exp) e.add(x);
        List<Integer> got = Support.toList(new Solution().oddEvenList(Support.build(a)));
        if (!got.equals(e)) throw new AssertionError(Arrays.toString(a) + " expected " + e + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4, 5}, new int[]{1, 3, 5, 2, 4});
        check(new int[]{2, 1, 3, 5, 6, 4, 7}, new int[]{2, 3, 6, 7, 1, 5, 4});
        check(new int[]{}, new int[]{});
        check(new int[]{1}, new int[]{1});
        check(new int[]{1, 2}, new int[]{1, 2});
        check(new int[]{-1000000, 5, 5, 1000000}, new int[]{-1000000, 5, 5, 1000000});
        Random rnd = new Random(328);
        for (int t = 0; t < 200; t++) {
            int n = rnd.nextInt(12);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(21) - 10;
            List<Integer> e = brute(a);
            int[] ex = new int[e.size()];
            for (int i = 0; i < ex.length; i++) ex[i] = e.get(i);
            check(a, ex);
        }
        System.out.println("all tests ok");
    }
}
