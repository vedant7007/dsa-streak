import java.util.*;

public class SolutionTest {
    static int brute(int[] a) {
        int x = 0;
        for (int v : a) x ^= v;
        return x;
    }
    static void check(int[] a, int exp) {
        int got = new Solution().singleNonDuplicate(a);
        if (got != exp) throw new AssertionError(Arrays.toString(a) + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(new int[]{1, 1, 2, 3, 3, 4, 4, 8, 8}, 2);
        check(new int[]{3, 3, 7, 7, 10, 11, 11}, 10);
        check(new int[]{5}, 5);
        check(new int[]{0, 1, 1}, 0);
        check(new int[]{1, 1, 100000}, 100000);
        check(new int[]{0, 0, 2, 2, 3}, 3);
        Random rnd = new Random(540);
        for (int t = 0; t < 200; t++) {
            int m = rnd.nextInt(10);
            TreeSet<Integer> s = new TreeSet<>();
            while (s.size() < m + 1) s.add(rnd.nextInt(100001));
            List<Integer> vals = new ArrayList<>(s);
            int single = vals.get(rnd.nextInt(vals.size()));
            int[] a = new int[2 * m + 1];
            int i = 0;
            for (int v : vals) {
                a[i++] = v;
                if (v != single) a[i++] = v;
            }
            check(a, brute(a));
        }
        System.out.println("all tests ok");
    }
}
