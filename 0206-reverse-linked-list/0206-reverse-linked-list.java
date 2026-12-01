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
    public ListNode reverseList(ListNode head) {
        ListNode ptr = head;
        ArrayList<Integer> arr = new ArrayList<>();
        while(ptr != null){
            arr.add(ptr.val);
            ptr = ptr.next;
        } 
        Collections.reverse(arr);
        ptr = head;
        for(int i : arr){
            ptr.val = i;
            ptr = ptr.next;
        }
        return head;
    }
}