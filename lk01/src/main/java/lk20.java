public class lk20 {
    static class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }
    public boolean isPalindrome(ListNode head) {
        if (head == null || head.next == null) return true;

        ListNode slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondHalf = reverse(slow.next);
        ListNode p1 = head, p2 = secondHalf;
        boolean ok = true;

        while (ok && p2 != null) {
            if (p1.val != p2.val) ok = false;
            p1 = p1.next;
            p2 = p2.next;
        }
        slow.next = reverse(secondHalf);
        return ok;
    }

    private ListNode reverse(ListNode node) {
        ListNode prev = null;
        while (node != null) {
            ListNode nxt = node.next;
            node.next = prev;
            prev = node;
            node = nxt;
        }
        return prev;
    }

    // main 测试
    public static void main(String[] args) {
        lk20 solution = new lk20();

        // 示例1：1 -> 2 -> 2 -> 1
        ListNode h1 = new ListNode(1, new ListNode(2, new ListNode(2, new ListNode(1))));
        System.out.println(solution.isPalindrome(h1)); // true

        // 示例2：1 -> 2
        ListNode h2 = new ListNode(1, new ListNode(2));
        System.out.println(solution.isPalindrome(h2)); // false
    }
}
