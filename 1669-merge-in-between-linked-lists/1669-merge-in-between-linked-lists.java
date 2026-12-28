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
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {
        ListNode slow = list1;
        ListNode fast = list1;
        ListNode dummy = new ListNode(0);
        dummy.next = list1;
        while(fast.next != null && b+1 > 0){
            if(a-1 != 0){
                slow = slow.next;
                a--;
            }
            fast = fast.next;
            b--;
        }
        slow.next = list2;
        ListNode temp = list2;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = fast;
        return dummy.next;
    }
}