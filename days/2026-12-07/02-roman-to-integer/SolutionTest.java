public class SolutionTest {
    static void check(String s, int exp) {
        int got = new Solution().romanToInt(s);
        if (got != exp) throw new AssertionError("romanToInt(\"" + s + "\") expected " + exp + " got " + got);
    }

    // reference: integer -> roman, then check round trip
    static String toRoman(int x) {
        int[] v = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] r = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < v.length; i++) while (x >= v[i]) { sb.append(r[i]); x -= v[i]; }
        return sb.toString();
    }

    public static void main(String[] args) {
        check("III", 3);
        check("LVIII", 58);
        check("MCMXCIV", 1994);
        check("I", 1);
        check("IV", 4);
        check("IX", 9);
        check("XL", 40);
        check("CD", 400);
        check("MMMCMXCIX", 3999);
        for (int x = 1; x <= 3999; x++) check(toRoman(x), x);
        System.out.println("All tests passed");
    }
}
