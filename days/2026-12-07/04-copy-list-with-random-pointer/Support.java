import java.util.*;

class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

class Support {
    // vals[i] and rnd[i] (index or null) like LeetCode [[val, random_index], ...]
    static Node build(int[] vals, Integer[] rnd) {
        int n = vals.length;
        if (n == 0) return null;
        Node[] a = new Node[n];
        for (int i = 0; i < n; i++) a[i] = new Node(vals[i]);
        for (int i = 0; i + 1 < n; i++) a[i].next = a[i + 1];
        for (int i = 0; i < n; i++) a[i].random = rnd[i] == null ? null : a[rnd[i]];
        return a[0];
    }

    static List<Node> nodes(Node h) {
        List<Node> out = new ArrayList<>();
        for (Node c = h; c != null; c = c.next) out.add(c);
        return out;
    }

    static String show(Node h) {
        List<Node> ns = nodes(h);
        Map<Node, Integer> idx = new IdentityHashMap<>();
        for (int i = 0; i < ns.size(); i++) idx.put(ns.get(i), i);
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < ns.size(); i++) {
            if (i > 0) sb.append(",");
            Node r = ns.get(i).random;
            sb.append("[").append(ns.get(i).val).append(",").append(r == null ? "null" : String.valueOf(idx.get(r))).append("]");
        }
        return sb.append("]").toString();
    }
}
