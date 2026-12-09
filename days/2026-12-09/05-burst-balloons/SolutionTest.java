import java.util.*;

public class SolutionTest {
    static int brute(List<Integer> a) {
        if (a.isEmpty()) return 0;
        int best = 0;
        for (int i = 0; i < a.size(); i++) {
            int l = i == 0 ? 1 : a.get(i - 1), r = i == a.size() - 1 ? 1 : a.get(i + 1);
            List<Integer> b = new ArrayList<>(a);
            b.remove(i);
            best = Math.max(best, l * a.get(i) * r + brute(b));
        }
        return best;
    }

    static void check(int[] a, int exp, String name) {
        int got = new Solution().maxCoins(a);
        if (got != exp) throw new AssertionError(name + ": expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{3,1,5,8}, 167, "ex1");
        check(new int[]{1,5}, 10, "ex2");
        check(new int[]{7}, 7, "single");
        check(new int[]{0}, 0, "single zero");
        check(new int[]{0,0,0}, 0, "all zero");
        check(new int[]{2,2,2}, 2*2*2 + 2*2 + 2, "duplicates");
        int[] big = new int[300];
        Arrays.fill(big, 100);
        int got = new Solution().maxCoins(big);
        if (got <= 0) throw new AssertionError("max size: bad result " + got);
        Random r = new Random(9);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(6);
            int[] a = new int[n];
            List<Integer> l = new ArrayList<>();
            for (int i = 0; i < n; i++) { a[i] = r.nextInt(10); l.add(a[i]); }
            check(a, brute(l), "random " + t);
        }
        System.out.println("All tests passed");
    }
}
