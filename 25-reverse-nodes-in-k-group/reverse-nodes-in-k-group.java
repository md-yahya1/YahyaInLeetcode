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

    public ListNode reverse(ListNode head)
    {
        ListNode prev = null;
        ListNode curr = head;

        while(curr != null)
        {
            ListNode nextNode = curr.next;
            curr.next = prev;

            prev = curr;
            curr = nextNode;
        }

        return prev;
    }

    public ListNode getKthNode(ListNode curr, int k)
    {
        k -= 1;
        while(curr != null && k > 0)
        {
            curr = curr.next;
            k--;
        }

        return curr;
    }


    public ListNode reverseKGroup(ListNode head, int k) {
        
        ListNode temp = head;
        ListNode prev = null;

        while(temp != null)
        {
            ListNode kthNode = getKthNode(temp, k);
            if(kthNode == null)
            {
                break;
                
            }

            ListNode nextNode = kthNode.next;
            kthNode.next = null;

            reverse(temp);

            if(prev == null)
            {
                head = kthNode;
            }
            else{
                prev.next = kthNode;
            }

            prev = temp;
            prev.next = nextNode;
            temp = nextNode;
        }

        return head;
    }
}