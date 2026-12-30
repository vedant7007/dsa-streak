import java.util.*;

public class SolutionTest {
    static void check(String[] arr, int k, String exp) {
        String got = new Solution().kthDistinct(arr.clone(), k);
        if (!got.equals(exp)) throw new AssertionError("arr=" + Arrays.toString(arr) + " k=" + k + " expected \"" + exp + "\" got \"" + got + "\"");
    }

    static String brute(String[] arr, int k) {
        for (int i = 0; i < arr.length; i++) {
            int c = 0;
            for (String t : arr) if (t.equals(arr[i])) c++;
            if (c == 1 && --k == 0) return arr[i];
        }
        return "";
    }

    public static void main(String[] args) {
        check(new String[]{"d", "b", "c", "b", "c", "a"}, 2, "a");
        check(new String[]{"aaa", "aa", "a"}, 1, "aaa");
        check(new String[]{"a", "b", "a"}, 3, "");
        check(new String[]{"z"}, 1, "z");
        check(new String[]{"x", "x", "x"}, 1, "");
        check(new String[]{"a", "b", "c"}, 3, "c");
        check(new String[]{"ab", "ba", "ab", "ba", "c"}, 1, "c");
        Random rnd = new Random(7);
        for (int it = 0; it < 200; it++) {
            int n = 1 + rnd.nextInt(10);
            String[] arr = new String[n];
            for (int i = 0; i < n; i++) arr[i] = String.valueOf((char) ('a' + rnd.nextInt(5)));
            int k = 1 + rnd.nextInt(n);
            check(arr, k, brute(arr, k));
        }
        System.out.println("all tests ok");
    }
}
