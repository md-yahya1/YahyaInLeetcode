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
    public ListNode partition(ListNode head, int x) {
        
        ListNode small = new ListNode(0);
        ListNode high = new ListNode(0);

        ListNode smallHeader = small;
        ListNode highHeader = high;

        while( head != null )
        {
            if(head.val < x)
            {
                smallHeader.next = head;
                smallHeader = smallHeader.next;
            }
            else{
                highHeader.next = head;
                highHeader = highHeader.next;
            }

            head = head.next;
        }

        highHeader.next = null;
        smallHeader.next = high.next;

        return small.next;

    }
}