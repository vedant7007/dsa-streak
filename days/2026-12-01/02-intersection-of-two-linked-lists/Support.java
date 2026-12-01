class ListNode {
    int val;
    ListNode next;
    ListNode(int x) { val = x; next = null; }
}

class Support {
    // builds listA and listB so they share nodes from index skipA / skipB on (if intersectVal != 0)
    static ListNode[] build(int intersectVal, int[] a, int[] b, int skipA, int skipB) {
        ListNode[] na = new ListNode[a.length];
        for (int i = a.length - 1; i >= 0; i--) { na[i] = new ListNode(a[i]); if (i + 1 < a.length) na[i].next = na[i + 1]; }
        ListNode shared = intersectVal == 0 ? null : na[skipA];
        int stop = intersectVal == 0 ? b.length : skipB;
        ListNode hb = shared;
        for (int i = stop - 1; i >= 0; i--) { ListNode x = new ListNode(b[i]); x.next = hb; hb = x; }
        return new ListNode[]{a.length == 0 ? null : na[0], hb, shared};
    }
}
