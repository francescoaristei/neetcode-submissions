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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        Map<Integer, ListNode> map = new HashMap<>();
        int i = 1;

        ListNode node = head;

        while (node != null && i <= right) {
            if (i >= left && i <= right) {
                map.put(i, node);
            }
            node = node.next;
            i++;
        }

        while (left < right) {
            int temp = map.get(left).val;
            map.get(left).val = map.get(right).val;
            map.get(right).val = temp;
            left++;
            right--;
        }
        return head;
    }
}