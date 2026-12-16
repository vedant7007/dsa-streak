import java.util.*;

public class SolutionTest {
    static List<Integer> brute(int[] a, int k) {
        List<Integer> res = new ArrayList<>();
        int n = a.length;
        if (n == 0) return res;
        int s = (int) (((long) n - k % n) % n);
        for (int i = 0; i < n; i++) res.add(a[(s + i) % n]);
        return res;
    }
    static void check(int[] a, int k, int[] exp) {
        List<Integer> e = new ArrayList<>();
        for (int x : exp) e.add(x);
        List<Integer> got = Support.toList(new Solution().rotateRight(Support.build(a), k));
        if (!got.equals(e)) throw new AssertionError("head=" + Arrays.toString(a) + " k=" + k + " expected " + e + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 2, 3, 4, 5}, 2, new int[]{4, 5, 1, 2, 3});
        check(new int[]{0, 1, 2}, 4, new int[]{2, 0, 1});
        check(new int[]{}, 3, new int[]{});
        check(new int[]{1}, 99, new int[]{1});
        check(new int[]{1, 2}, 0, new int[]{1, 2});
        check(new int[]{1, 2, 3}, 3, new int[]{1, 2, 3});
        check(new int[]{-100, 100, 5}, 2000000000, new int[]{100, 5, -100});
        Random rnd = new Random(61);
        for (int t = 0; t < 200; t++) {
            int n = rnd.nextInt(8);
            int[] a = new int[n];
            for (int i = 0; i < n; i++) a[i] = rnd.nextInt(201) - 100;
            int k = rnd.nextInt(5) == 0 ? rnd.nextInt(2000000001) : rnd.nextInt(20);
            List<Integer> e = brute(a, k);
            int[] ex = new int[e.size()];
            for (int i = 0; i < ex.length; i++) ex[i] = e.get(i);
            check(a, k, ex);
        }
        System.out.println("all tests ok");
    }
}
