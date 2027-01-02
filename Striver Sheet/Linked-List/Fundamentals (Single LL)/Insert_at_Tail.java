/*
Definition of singly linked list:
class ListNode{
    public int data;
    public ListNode next;
    ListNode() { data = 0; next = null; }
    ListNode(int x) { data = x; next = null; }
    ListNode(int x, ListNode next) { data = x; this.next = next; }
}
*/

class Solution {
    public ListNode insertAtTail(ListNode head, int X) {
        ListNode temp = head;

        ListNode a = new ListNode(X, null);

        if(head == null)
            return a;

        while(temp.next != null)
            temp = temp.next;

        temp.next = a;

        return head;
    }
}