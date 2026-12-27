public class SolutionTest {
    static String brute(int t) {
        if (t == 0) return "Green";
        if (t == 30) return "Orange";
        if (30 < t && t <= 90) return "Red";
        return "Invalid";
    }
    static void check(int t, String exp) {
        String got = new Solution().trafficSignal(t);
        if (!got.equals(exp)) throw new AssertionError("timer=" + t + " expected " + exp + " got " + got);
    }
    public static void main(String[] args) {
        check(60, "Red");
        check(5, "Invalid");
        check(0, "Green");
        check(30, "Orange");
        check(31, "Red");
        check(90, "Red");
        check(91, "Invalid");
        check(29, "Invalid");
        check(1000, "Invalid");
        for (int t = 0; t <= 1000; t++) check(t, brute(t));
        System.out.println("all tests passed");
    }
}
