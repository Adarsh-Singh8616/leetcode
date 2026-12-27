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
    public int gcd(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while(fast != null ){
            int a = slow.val;
            int b = fast.val;
            int temp1 = gcd(a,b);
            ListNode temp = new ListNode(temp1);
            temp.next = slow.next;
            slow.next = temp;

            slow = slow.next.next;
            fast = fast.next;
        }
        return head;
    }

}