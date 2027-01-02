import java.util.*;

public class SolutionTest {
    static long comb(int n, int k) {
        long r = 1;
        for (int i = 1; i <= k; i++) r = r * (n - k + i) / i;
        return r;
    }

    public static void main(String[] args) {
        String e1 = "[[1], [1, 1], [1, 2, 1], [1, 3, 3, 1], [1, 4, 6, 4, 1]]";
        String g1 = new Solution().generate(5).toString();
        if (!g1.equals(e1)) throw new AssertionError("numRows=5 expected " + e1 + " got " + g1);
        String g2 = new Solution().generate(1).toString();
        if (!g2.equals("[[1]]")) throw new AssertionError("numRows=1 expected [[1]] got " + g2);
        String g3 = new Solution().generate(2).toString();
        if (!g3.equals("[[1], [1, 1]]")) throw new AssertionError("numRows=2 got " + g3);
        for (int n = 1; n <= 30; n++) {
            List<List<Integer>> res = new Solution().generate(n);
            if (res.size() != n) throw new AssertionError("numRows=" + n + " size " + res.size());
            for (int i = 0; i < n; i++) {
                if (res.get(i).size() != i + 1) throw new AssertionError("row " + i + " wrong length");
                for (int j = 0; j <= i; j++)
                    if (res.get(i).get(j) != comb(i, j))
                        throw new AssertionError("row " + i + " col " + j + " expected " + comb(i, j) + " got " + res.get(i).get(j));
            }
        }
        System.out.println("all tests ok");
    }
}
