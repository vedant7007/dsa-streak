class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) return null;
        Node cur = head;
        while (cur != null) {
            Node nxt = new Node(cur.val);
            nxt.next = cur.next;
            cur.next = nxt;
            cur = nxt.next;
        }
        cur = head;
        while (cur != null) {
            if (cur.random != null) cur.next.random = cur.random.next;
            cur = cur.next.next;
        }
        Node res = head.next;
        cur = head;
        while (cur != null) {
            Node cp = cur.next;
            cur.next = cp.next;
            if (cp.next != null) cp.next = cp.next.next;
            cur = cur.next;
        }
        return res;
    }
}
