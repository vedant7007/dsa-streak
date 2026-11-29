import java.util.*;

public class SolutionTest {
    static List<Integer> brute(int[] a) {
        List<Integer> out = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            int c = 0;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[i]) c++;
            out.add(c);
        }
        return out;
    }

    static void check(int[] a, List<Integer> exp) {
        List<Integer> got = new Solution().countSmaller(a);
        if (!got.equals(exp)) throw new AssertionError("nums=" + Arrays.toString(a) + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(new int[]{5, 2, 6, 1}, Arrays.asList(2, 1, 1, 0));
        check(new int[]{-1}, Arrays.asList(0));
        check(new int[]{-1, -1}, Arrays.asList(0, 0));
        check(new int[]{10000, -10000}, Arrays.asList(1, 0));
        check(new int[]{-10000, 10000}, Arrays.asList(0, 0));
        check(new int[]{3, 3, 3, 1}, Arrays.asList(1, 1, 1, 0));
        int n = 100000;
        int[] dec = new int[n];
        for (int i = 0; i < n; i++) dec[i] = 10000 - (i % 20001);
        List<Integer> got = new Solution().countSmaller(dec);
        if (got.size() != n || got.get(n - 1) != 0) throw new AssertionError("max size run broken");
        Random r = new Random(13);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + r.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = r.nextInt(2 == t % 3 ? 20001 : 9) - (t % 3 == 2 ? 10000 : 4);
            check(a, brute(a));
        }
        System.out.println("all tests passed");
    }
}
