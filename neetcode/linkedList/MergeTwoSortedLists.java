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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode next = null;
        ListNode res = new ListNode(0);
        ListNode start = res;

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                res.next = list1;
                list1 = list1.next;
            }
            else {
                res.next = list2;
                list2 = list2.next;
            }
            res = res.next; // двигать, чтоб не затирать
        }

        if (list1 != null) res.next = list1; // хвост добавляем
        else res.next = list2;

        return start.next; // смешаем старт с нуля
    }
}