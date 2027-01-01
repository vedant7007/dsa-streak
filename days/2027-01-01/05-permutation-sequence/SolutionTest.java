import java.util.*;

public class SolutionTest {
    static List<String> all(int n) {
        char[] c = new char[n];
        for (int i = 0; i < n; i++) c[i] = (char) ('1' + i);
        List<String> out = new ArrayList<>();
        while (true) {
            out.add(new String(c));
            int i = n - 2;
            while (i >= 0 && c[i] >= c[i + 1]) i--;
            if (i < 0) break;
            int j = n - 1;
            while (c[j] <= c[i]) j--;
            char t = c[i]; c[i] = c[j]; c[j] = t;
            for (int l = i + 1, r = n - 1; l < r; l++, r--) { t = c[l]; c[l] = c[r]; c[r] = t; }
        }
        return out;
    }

    static void check(int n, int k, String exp) {
        String got = new Solution().getPermutation(n, k);
        if (!got.equals(exp)) throw new AssertionError("n=" + n + " k=" + k + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(3, 3, "213");
        check(4, 9, "2314");
        check(3, 1, "123");
        check(1, 1, "1");
        check(9, 362880, "987654321");
        check(9, 1, "123456789");
        check(2, 2, "21");
        for (int n = 1; n <= 7; n++) {
            List<String> p = all(n);
            for (int k = 1; k <= p.size(); k++) check(n, k, p.get(k - 1));
        }
        List<String> p9 = all(9);
        Random rnd = new Random(60);
        for (int it = 0; it < 200; it++) {
            int k = 1 + rnd.nextInt(p9.size());
            check(9, k, p9.get(k - 1));
        }
        System.out.println("all tests ok");
    }
}
