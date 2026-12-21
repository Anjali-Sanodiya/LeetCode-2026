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
    public ListNode sortList(ListNode head) {
        ListNode curr= head;
        ArrayList<Integer> list= new ArrayList<>();

        while(curr != null){
            list.add(curr.val);
            curr = curr.next;
        }

        curr= head;
        Collections.sort(list);
        int sz= list.size();

        for(int i=0; i<sz; i++){
            curr.val = list.get(i);
            curr= curr.next;
        }
        return head;
    }
}