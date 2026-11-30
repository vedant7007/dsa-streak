import java.util.*;

public class SolutionTest {
    static String[] M = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    static List<String> brute(String d) {
        List<String> cur = new ArrayList<>();
        if (d.isEmpty()) return cur;
        cur.add("");
        for (char ch : d.toCharArray()) {
            List<String> nxt = new ArrayList<>();
            for (String s : cur) for (char c : M[ch - '0'].toCharArray()) nxt.add(s + c);
            cur = nxt;
        }
        return cur;
    }

    static void check(String d, List<String> exp) {
        List<String> got = new ArrayList<>(new Solution().letterCombinations(d));
        List<String> e = new ArrayList<>(exp);
        Collections.sort(got);
        Collections.sort(e);
        if (!got.equals(e)) throw new AssertionError("digits " + d + " expected " + e + " got " + got);
    }

    public static void main(String[] args) {
        check("23", Arrays.asList("ad", "ae", "af", "bd", "be", "bf", "cd", "ce", "cf"));
        check("2", Arrays.asList("a", "b", "c"));
        check("", new ArrayList<>());
        check("7", Arrays.asList("p", "q", "r", "s"));
        check("22", Arrays.asList("aa", "ab", "ac", "ba", "bb", "bc", "ca", "cb", "cc"));
        List<String> g = new Solution().letterCombinations("7999");
        if (g.size() != 256) throw new AssertionError("7999 expected 256 got " + g.size());
        if (new HashSet<>(g).size() != 256) throw new AssertionError("7999 has duplicates");
        Random r = new Random(9);
        for (int t = 0; t < 200; t++) {
            StringBuilder sb = new StringBuilder();
            int len = 1 + r.nextInt(4);
            for (int i = 0; i < len; i++) sb.append((char) ('2' + r.nextInt(8)));
            check(sb.toString(), brute(sb.toString()));
        }
        System.out.println("all tests passed");
    }
}
