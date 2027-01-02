import java.util.*;

public class SolutionTest {
    static String best;

    static void bt(Map<String, List<String>> g, Map<String, boolean[]> used, String u, List<String> path, int left) {
        if (best != null) return;
        if (left == 0) { best = String.join(",", path); return; }
        List<String> out = g.getOrDefault(u, new ArrayList<>());
        boolean[] us = used.get(u);
        for (int i = 0; i < out.size(); i++) {
            if (us[i]) continue;
            us[i] = true;
            path.add(out.get(i));
            bt(g, used, out.get(i), path, left - 1);
            path.remove(path.size() - 1);
            us[i] = false;
        }
    }

    static String brute(List<List<String>> tickets) {
        Map<String, List<String>> g = new HashMap<>();
        for (List<String> t : tickets) g.computeIfAbsent(t.get(0), k -> new ArrayList<>()).add(t.get(1));
        Map<String, boolean[]> used = new HashMap<>();
        for (Map.Entry<String, List<String>> e : g.entrySet()) {
            Collections.sort(e.getValue());
            used.put(e.getKey(), new boolean[e.getValue().size()]);
        }
        best = null;
        List<String> path = new ArrayList<>();
        path.add("JFK");
        bt(g, used, "JFK", path, tickets.size());
        return best;
    }

    static List<List<String>> tk(String... s) {
        List<List<String>> r = new ArrayList<>();
        for (int i = 0; i < s.length; i += 2) r.add(Arrays.asList(s[i], s[i + 1]));
        return r;
    }

    static void check(List<List<String>> t, String exp) {
        String got = String.join(",", new Solution().findItinerary(t));
        if (!got.equals(exp)) throw new AssertionError("tickets=" + t + " expected " + exp + " got " + got);
    }

    public static void main(String[] args) {
        check(tk("MUC", "LHR", "JFK", "MUC", "SFO", "SJC", "LHR", "SFO"), "JFK,MUC,LHR,SFO,SJC");
        check(tk("JFK", "SFO", "JFK", "ATL", "SFO", "ATL", "ATL", "JFK", "ATL", "SFO"), "JFK,ATL,JFK,SFO,ATL,SFO");
        check(tk("JFK", "AAA"), "JFK,AAA");
        check(tk("JFK", "KUL", "JFK", "NRT", "NRT", "JFK"), "JFK,NRT,JFK,KUL");
        check(tk("JFK", "AAA", "AAA", "JFK", "JFK", "AAA", "AAA", "JFK"), "JFK,AAA,JFK,AAA,JFK");
        check(tk("JFK", "BBB", "BBB", "JFK", "JFK", "AAA"), "JFK,BBB,JFK,AAA");
        List<List<String>> big = new ArrayList<>();
        for (int i = 0; i < 150; i++) { big.add(Arrays.asList("JFK", "AAA")); big.add(Arrays.asList("AAA", "JFK")); }
        StringBuilder sb = new StringBuilder("JFK");
        for (int i = 0; i < 150; i++) sb.append(",AAA,JFK");
        check(big, sb.toString());
        Random rnd = new Random(332);
        String[] ap = {"JFK", "AAA", "BBB", "CCC"};
        for (int it = 0; it < 200; it++) {
            int len = 1 + rnd.nextInt(7);
            List<List<String>> t = new ArrayList<>();
            String cur = "JFK";
            for (int i = 0; i < len; i++) {
                String nx;
                do nx = ap[rnd.nextInt(ap.length)]; while (nx.equals(cur));
                t.add(Arrays.asList(cur, nx));
                cur = nx;
            }
            Collections.shuffle(t, rnd);
            check(t, brute(t));
        }
        System.out.println("all tests ok");
    }
}
