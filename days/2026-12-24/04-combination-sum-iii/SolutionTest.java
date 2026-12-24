import java.util.*;

public class SolutionTest {
    static List<String> norm(List<List<Integer>> l) {
        List<String> out = new ArrayList<>();
        for (List<Integer> c : l) { List<Integer> s = new ArrayList<>(c); Collections.sort(s); out.add(s.toString()); }
        Collections.sort(out);
        return out;
    }
    static List<List<Integer>> brute(int k, int n) {
        List<List<Integer>> res = new ArrayList<>();
        for (int mask = 0; mask < 512; mask++) {
            if (Integer.bitCount(mask) != k) continue;
            int s = 0;
            List<Integer> c = new ArrayList<>();
            for (int i = 0; i < 9; i++) if ((mask >> i & 1) == 1) { s += i + 1; c.add(i + 1); }
            if (s == n) res.add(c);
        }
        return res;
    }
    static void check(int k, int n, List<List<Integer>> exp) {
        List<String> got = norm(new Solution().combinationSum3(k, n)), e = norm(exp);
        if (!got.equals(e)) throw new AssertionError("k=" + k + " n=" + n + " expected " + e + " got " + got);
        if (new HashSet<>(got).size() != got.size()) throw new AssertionError("duplicates for k=" + k + " n=" + n);
    }
    public static void main(String[] args) {
        check(3, 7, List.of(List.of(1, 2, 4)));
        check(3, 9, List.of(List.of(1, 2, 6), List.of(1, 3, 5), List.of(2, 3, 4)));
        check(4, 1, List.of());
        check(9, 45, List.of(List.of(1, 2, 3, 4, 5, 6, 7, 8, 9)));
        check(9, 46, List.of());
        check(2, 18, List.of());
        check(2, 17, List.of(List.of(8, 9)));
        check(2, 60, List.of());
        for (int k = 2; k <= 9; k++)
            for (int n = 1; n <= 60; n++) check(k, n, brute(k, n));
        System.out.println("all tests passed");
    }
}
