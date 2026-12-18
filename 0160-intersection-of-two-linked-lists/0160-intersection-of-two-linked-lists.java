/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode tempA = headA;
        int sizeA = 0;
        while(tempA != null){
            tempA = tempA.next;
            sizeA++;
        }
        ListNode tempB = headB;
        int sizeB = 0;
        while(tempB != null){
            tempB = tempB.next;
            sizeB++;
        }
        if(sizeB > sizeA){
            int sub = sizeB - sizeA;
            ListNode temp = headB;
            while(sub > 0){
                temp = temp.next;
                sub--;
            }
            headB = temp;
            while(headA != null){
                if(headA == headB){
                    return headA;
                }
                headA = headA.next;
                headB = headB.next;
            }
        }
        if(sizeA > sizeB){
            int sub = sizeA - sizeB;
            ListNode temp = headA;
            while(sub > 0){
                temp = temp.next;
                sub--;
            }
            headA = temp;
            while(headB != null){
                if(headA == headB){
                    return headB;
                }
                headA = headA.next;
                headB = headB.next;
            }
        }
        if(sizeA == sizeB){
    while(headA != headB){
        headA = headA.next;
        headB = headB.next;
    }
    return headA;
}
        return null;
    }
}