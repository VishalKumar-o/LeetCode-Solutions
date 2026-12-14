/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode detectCycle(ListNode head) {
        // approch 1
        // Set<ListNode> set=new HashSet<>();
        // ListNode curr=head;
        // while(curr!=null){
        //     if(set.contains(curr))
        //     return curr;
        //     set.add(curr);
        //     curr=curr.next;
        // }     
        // return null;  


        // approach 2 

        ListNode slow=head,fast=head;
        while(fast!=null&&fast.next!=null){
            fast=fast.next.next;
            slow=slow.next;
            if(slow==fast)
            break;
        }
        if(fast==null||fast.next==null)
        return null;
        ListNode curr=head;
        while(curr!=slow){
            curr=curr.next;
            slow=slow.next;
        }
        return curr;

    }
}