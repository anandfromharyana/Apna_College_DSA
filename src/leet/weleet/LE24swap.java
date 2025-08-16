package leet.weleet;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class LE24swap {

    public static ListNode swapPairs(ListNode head) {


       // ArrayList<Integer> arrr = new ArrayList<>();
//
//        while (head != null){
//            arrr.add(head.val);
//            head = head.next;
//        }


        ListNode dummy = new ListNode() ;
        ListNode nehead = dummy ;



        while (head.next != null){

            dummy.val = head.next.val;
            dummy.next = new ListNode();
            dummy = dummy.next;
            dummy.val = head.val;

            head = head.next;
        }



        return  nehead.next;
    }



    public static void main(String[] args) {
        int temp[] = {1,2,3,4};
        ListNode dummy = new ListNode();
        ListNode head = dummy;

        for (int num : temp){
            dummy.next = new ListNode();
            dummy = dummy.next;
            dummy.val = num ;
        }

        ListNode.prin(swapPairs(head.next));

        ListNode.prin(head.next);
    }
}
//class Solution {
//    public ListNode swapPairs(ListNode head) {
//        if (head == null || head.next == null) return head;
//
//        // Dummy node to simplify edge cases
//        ListNode dummy = new ListNode(0);
//        dummy.next = head;
//        ListNode prev = dummy;
//
//        while (head != null && head.next != null) {
//            ListNode first = head;
//            ListNode second = head.next;
//
//            // Swap nodes
//            first.next = second.next;
//            second.next = first;
//            prev.next = second;
//
//            // Move to the next pair
//            prev = first;
//            head = first.next;
//        }
//
//        return dummy.next;
//    }
//}