public class lk22 {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    public static ListNode detectCycle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                ListNode p = head;
                while (p != slow) {
                    p = p.next;
                    slow = slow.next;
                }
                return p;
            }
        }

        return null;
    }

    public static void main(String[] args) {
        // 示例1：3 -> 2 -> 0 -> -4，-4 接回 2
        ListNode n1 = new ListNode(3);
        ListNode n2 = new ListNode(2);
        ListNode n3 = new ListNode(0);
        ListNode n4 = new ListNode(-4);

        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2;

        ListNode res1 = detectCycle(n1);
        System.out.println("示例1：" + (res1 == null ? "null" : res1.val));

        // 示例2：1 -> 2，2 接回 1
        ListNode m1 = new ListNode(1);
        ListNode m2 = new ListNode(2);

        m1.next = m2;
        m2.next = m1;

        ListNode res2 = detectCycle(m1);
        System.out.println("示例2：" + (res2 == null ? "null" : res2.val));

        // 示例3：单个节点，无环
        ListNode k1 = new ListNode(1);
        ListNode res3 = detectCycle(k1);
        System.out.println("示例3：" + (res3 == null ? "null" : res3.val));
    }
}
