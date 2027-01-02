/*
Definition of ListNode
class ListNode {
    int val;
    ListNode next;

    ListNode(int value) {
        this.val = value;
        this.next = null;
    }
}
*/

class Solution {
    public boolean searchKey(ListNode head, int key) {
        ListNode temp = head;

        while(temp != null && temp.val != key){
            temp = temp.next;
        }    

        return temp == null ? false : true;
    }
}