import java.util.*;

public class SolutionTest {
    static boolean ok(String p) {
        if (p.isEmpty() || p.length() > 3) return false;
        if (p.length() > 1 && p.charAt(0) == '0') return false;
        return Integer.parseInt(p) <= 255;
    }
    static List<String> brute(String s) {
        List<String> res = new ArrayList<>();
        int n = s.length();
        for (int a = 1; a < n; a++)
            for (int b = a + 1; b < n; b++)
                for (int c = b + 1; c < n; c++) {
                    String w = s.substring(0, a), x = s.substring(a, b), y = s.substring(b, c), z = s.substring(c);
                    if (ok(w) && ok(x) && ok(y) && ok(z)) res.add(w + "." + x + "." + y + "." + z);
                }
        return res;
    }
    static void check(String s, List<String> exp) {
        List<String> got = new ArrayList<>(new Solution().restoreIpAddresses(s));
        List<String> e = new ArrayList<>(exp);
        Collections.sort(got);
        Collections.sort(e);
        if (!got.equals(e)) throw new AssertionError("s=" + s + " expected " + e + " got " + got);
    }
    public static void main(String[] args) {
        check("25525511135", Arrays.asList("255.255.11.135", "255.255.111.35"));
        check("0000", Arrays.asList("0.0.0.0"));
        check("101023", Arrays.asList("1.0.10.23", "1.0.102.3", "10.1.0.23", "10.10.2.3", "101.0.2.3"));
        check("1", Arrays.asList());
        check("111", Arrays.asList());
        check("255255255255", Arrays.asList("255.255.255.255"));
        check("256256256256", Arrays.asList());
        check("010010", Arrays.asList("0.10.0.10", "0.100.1.0"));
        check("12345678901234567890", Arrays.asList());
        Random rnd = new Random(93);
        for (int t = 0; t < 200; t++) {
            int n = 1 + rnd.nextInt(13);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < n; i++) sb.append(rnd.nextInt(4) == 0 ? '0' : (char) ('0' + rnd.nextInt(10)));
            check(sb.toString(), brute(sb.toString()));
        }
        System.out.println("all tests ok");
    }
}
