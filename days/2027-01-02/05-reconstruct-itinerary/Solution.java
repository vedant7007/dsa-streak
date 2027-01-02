import java.util.*;

class Solution {
    Map<String, PriorityQueue<String>> adj = new HashMap<>();
    LinkedList<String> res = new LinkedList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        for (List<String> t : tickets) {
            adj.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).add(t.get(1));
        }
        dfs("JFK");
        return res;
    }

    void dfs(String u) {
        PriorityQueue<String> pq = adj.get(u);
        while (pq != null && !pq.isEmpty()) dfs(pq.poll());
        res.addFirst(u);
    }
}
