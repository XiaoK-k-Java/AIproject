class ListNode1 {
    int val;
    ListNode1 next;
    ListNode1(int x) {
        val = x;
        next = null;
    }
}

public class lk21 {
    public static boolean hasCycle(ListNode1 head) {
        ListNode1 slow = head;
        ListNode1 fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        // 示例1
        ListNode1 n1 = new ListNode1(3);
        ListNode1 n2 = new ListNode1(2);
        ListNode1 n3 = new ListNode1(0);
        ListNode1 n4 = new ListNode1(-4);
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;
        n4.next = n2;
        System.out.println(hasCycle(n1));

        // 示例2
        ListNode1 m1 = new ListNode1(1);
        ListNode1 m2 = new ListNode1(2);
        m1.next = m2;
        m2.next = m1;
        System.out.println(hasCycle(m1));

        // 示例3
        ListNode1 p1 = new ListNode1(1);
        System.out.println(hasCycle(p1));
    }
}
