class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
}

class Support {
    static ListNode build(int[] a) {
        ListNode d = new ListNode(), t = d;
        for (int x : a) { t.next = new ListNode(x); t = t.next; }
        return d.next;
    }

    static String str(ListNode h) {
        StringBuilder sb = new StringBuilder("[");
        for (; h != null; h = h.next) sb.append(h.val).append(h.next != null ? "," : "");
        return sb.append("]").toString();
    }
}
