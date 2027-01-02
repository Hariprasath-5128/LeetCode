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
    public ListNode insertBeforeX(ListNode head, int X, int val) {
        
        ListNode a = new ListNode(val, null);
        if(head.data == X){
            a.next = head;
            return a;
         }

        ListNode temp = head;

        while(temp.next != null && temp.next.data != X){
            temp = temp.next;
        }
        
        if(temp.next == null)
            return head;

        ListNode temp2 = temp.next;
        temp.next = a;
        a.next = temp2;
        
        return head;
    }
}