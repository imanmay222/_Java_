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
    public ListNode lastNode(ListNode head){
        ListNode temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }return temp;
    }


    // used O(n^2) to do the re-ordering (brute force)--> still worked.
    public void reorderList(ListNode head) {
        ListNode left=head;
        ListNode right=lastNode(head);
        while(left!=right){
            ListNode curr=left.next;
            left.next=right;
            right.next=curr; //hence creating a loop , so need to break the loop.
            //update left.
            left=curr; //new left.
            ListNode prev=left;
            //assign new right.
            while(prev.next!=right){
                prev=prev.next;
            }
            right=prev;
            right.next=null;
            // left=curr;
        }
    }

    public ListNode reverseList(ListNode head){
        ListNode prev=null;
        ListNode curr=head;
        ListNode next;

        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        return prev;
    }


    // optimized O(n) --> 
    //steps : 1. Find the middle of the node using slow and fast pointer approach.
    // 2. break into 2 list.
    // 3. now merge the 2 list (Hence got the answer). 
    // Check the below code to understand the merge code. 
    public void reorderList(ListNode head){
        //base case.
        if(head==null || head.next==null){
            return;
        }

        //using slow and fast pointer to find the middle of the linked node.
        ListNode slow=head;
        ListNode fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        ListNode first=head;

        //reverse the 2nd half of the list.
        ListNode second=reverseList(slow.next);
        slow.next=null; //break the list into 2 equal halves.

        //merge the two list.

        while(second!=null){
            ListNode temp1=first.next;
            ListNode temp2=second.next;

            first.next=second;
            second.next=temp1;

            first=temp1;
            second=temp2;
        }
    }
}