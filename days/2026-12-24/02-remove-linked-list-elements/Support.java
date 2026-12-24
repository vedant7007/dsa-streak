import java.util.*;

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Support {
    static ListNode build(int[] a) {
        ListNode d = new ListNode(), cur = d;
        for (int x : a) { cur.next = new ListNode(x); cur = cur.next; }
        return d.next;
    }
    static List<Integer> toList(ListNode h) {
        List<Integer> res = new ArrayList<>();
        for (; h != null; h = h.next) res.add(h.val);
        return res;
    }
}
