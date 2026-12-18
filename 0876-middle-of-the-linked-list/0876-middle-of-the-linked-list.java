/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode middleNode(ListNode head) {
        int size = 0;
        int mid;
        ListNode temp = head;
        while(temp != null){
            temp = temp.next;
            size++;
        }
         mid = size/2;
         temp = head;
        while(mid > 0){
            temp = temp.next;
            mid--;
        }
        return temp;
    }
}