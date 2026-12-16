class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if (head == null || head.next == null) return head;
        int n = 1;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
            n++;
        }
        k %= n;
        if (k == 0) return head;
        ListNode cur = head;
        for (int i = 1; i < n - k; i++) cur = cur.next;
        ListNode res = cur.next;
        cur.next = null;
        tail.next = head;
        return res;
    }
}
