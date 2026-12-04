import java.math.BigInteger;
import java.util.*;

public class SolutionTest {
    static void check(int[] a, int[] b, String exp) {
        String got = Support.str(new Solution().addTwoNumbers(Support.build(a), Support.build(b)));
        if (!got.equals(exp)) throw new AssertionError(Arrays.toString(a) + " + " + Arrays.toString(b) + " expected " + exp + " got " + got);
    }

    static String rev(BigInteger x) {
        String s = new StringBuilder(x.toString()).reverse().toString();
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < s.length(); i++) sb.append(s.charAt(i)).append(i + 1 < s.length() ? "," : "");
        return sb.append("]").toString();
    }

    static BigInteger num(int[] a) {
        StringBuilder sb = new StringBuilder();
        for (int i = a.length - 1; i >= 0; i--) sb.append(a[i]);
        return new BigInteger(sb.toString());
    }

    public static void main(String[] args) {
        check(new int[]{2, 4, 3}, new int[]{5, 6, 4}, "[7,0,8]");
        check(new int[]{0}, new int[]{0}, "[0]");
        check(new int[]{9, 9, 9, 9, 9, 9, 9}, new int[]{9, 9, 9, 9}, "[8,9,9,9,0,0,0,1]");
        check(new int[]{5}, new int[]{5}, "[0,1]");
        check(new int[]{1}, new int[]{9, 9, 9}, "[0,0,0,1]");
        check(new int[]{0}, new int[]{7, 3}, "[7,3]");
        int[] big = new int[100];
        Arrays.fill(big, 9);
        int[] one = {1};
        int[] exp = new int[101];
        exp[100] = 1;
        check(big, one, Arrays.toString(exp).replace(" ", ""));
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            int[] a = new int[1 + rnd.nextInt(12)], b = new int[1 + rnd.nextInt(12)];
            for (int i = 0; i < a.length; i++) a[i] = rnd.nextInt(10);
            for (int i = 0; i < b.length; i++) b[i] = rnd.nextInt(10);
            if (a.length > 1 && a[a.length - 1] == 0) a[a.length - 1] = 1;
            if (b.length > 1 && b[b.length - 1] == 0) b[b.length - 1] = 1;
            check(a, b, rev(num(a).add(num(b))));
        }
        System.out.println("all tests passed");
    }
}
