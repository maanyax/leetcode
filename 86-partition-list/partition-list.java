class Solution {
    public ListNode partition(ListNode head, int x) {
        if(head==null || head.next==null) return head;
        ListNode h1 = new ListNode();
        ListNode curr1 = h1;
        ListNode h2 = new ListNode();
        ListNode curr2 = h2;
        while(head!=null) {
            if(head.val<x) {
                curr1.next = head;
                curr1 = curr1.next;
            }else {
                curr2.next = head;
                curr2 = curr2.next;
            }
            head = head.next;
        }
        curr1.next = null;
        curr2.next = null;
        if(h2.next!=null) {
            curr1.next = h2.next;
        }

        return h1.next;
    }
}