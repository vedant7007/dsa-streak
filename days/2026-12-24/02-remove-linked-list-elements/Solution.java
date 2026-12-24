class Solution {
    public ListNode removeElements(ListNode head, int val) {
        ListNode d = new ListNode(0, head), cur = d;
        while (cur.next != null) {
            if (cur.next.val == val) cur.next = cur.next.next;
            else cur = cur.next;
        }
        return d.next;
    }
}
