import java.util.*;

public class SolutionTest {
    static List<Integer> brute(List<Integer> b) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int x : b) cnt.merge(x, 1, Integer::sum);
        List<Integer> res = new ArrayList<>();
        for (int k : cnt.keySet()) if (cnt.get(k) % 2 == 1) res.add(k);
        Collections.sort(res);
        return res;
    }
    static void check(List<Integer> b, List<Integer> exp) {
        List<Integer> got = new Solution().toggleLightBulbs(new ArrayList<>(b));
        if (!got.equals(exp)) throw new AssertionError(b + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(Arrays.asList(10, 30, 20, 10), Arrays.asList(20, 30));
        check(Arrays.asList(100, 100), new ArrayList<>());
        check(Arrays.asList(1), Arrays.asList(1));
        check(Arrays.asList(5, 5, 5), Arrays.asList(5));
        check(Arrays.asList(100, 1, 50), Arrays.asList(1, 50, 100));
        List<Integer> all = new ArrayList<>();
        for (int i = 100; i >= 1; i--) all.add(i);
        List<Integer> sorted = new ArrayList<>();
        for (int i = 1; i <= 100; i++) sorted.add(i);
        check(all, sorted);
        Random r = new Random(1226);
        for (int t = 0; t < 200; t++) {
            int n = 1 + r.nextInt(100);
            List<Integer> b = new ArrayList<>();
            for (int i = 0; i < n; i++) b.add(1 + r.nextInt(r.nextBoolean() ? 10 : 100));
            check(b, brute(b));
        }
        System.out.println("all tests passed");
    }
}
