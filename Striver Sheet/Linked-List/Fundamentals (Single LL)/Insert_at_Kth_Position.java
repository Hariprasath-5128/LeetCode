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
    public ListNode insertAtKthPosition(ListNode head, int X, int K) {

        int k = K;
        
        ListNode a = new ListNode(X, null);
        if(k == 1){
            if(head == null)
                return a;
            else{
                a.next = head;
                head = a;
            }
         }

        ListNode temp = head;

        while(k-2 > 0){
            k--;
            temp = temp.next;
        }

        ListNode temp2 = temp.next;
        temp.next = a;
        a.next = temp2;
        
        return head;
    }
}