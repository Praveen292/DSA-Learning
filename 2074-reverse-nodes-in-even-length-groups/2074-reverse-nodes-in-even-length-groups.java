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
    public ListNode reverseEvenLengthGroups(ListNode head) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prevGrpTail = dummy;

        ListNode curr = head;

        int size = 1;

        while(curr != null){
            int count = 0;
            ListNode temp = curr;
            while(temp != null && count < size){
                count++;
                temp = temp.next;
            }

            ListNode grpstart = curr;
            ListNode nxtgrp = temp;
            ListNode grpEnd = grpstart;

            for(int i=1;i<count;i++){
                grpEnd = grpEnd.next;
            }

            if(count % 2 == 0){
                ListNode prev = nxtgrp;
                ListNode current = grpstart;

                for(int i=0;i<count;i++){
                    ListNode nxtnode = current.next;
                    current.next = prev;
                    prev = current;
                    current = nxtnode;
                }

                prevGrpTail.next = prev;

                grpstart.next = nxtgrp;

                prevGrpTail = grpstart;

            }
            else{
                prevGrpTail = grpEnd;
            }

            curr = nxtgrp;

            size++;
        }
        return dummy.next;
    }

}