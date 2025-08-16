package leet.weleet;

import leet.problems.ListNode;

public class duuiplitcate {

    public static leet.problems.ListNode deleteDuplicates(leet.problems.ListNode head ) {

        leet.problems.ListNode ll = new leet.problems.ListNode();
        leet.problems.ListNode tl = head ;
        for (int i = 0 ; i < 4 ; i++){
            ll.val = i;
            ll.next = ll ;
         }

         for (int i = 0 ; i < 4 ; i++){

            System.out.println(tl.val);
            tl.next =tl ;
        }

        return ll ;
    }
    public static void main(String[] args) {
        leet.problems.ListNode head = new leet.problems.ListNode();
        head = new leet.problems.ListNode(10);
        head = new ListNode(11);
//        head.val = 0 ;
//        head.next = new ListNode(1) ;
//        head.next.next = new ListNode(2) ;
//        head.next.next.next = new ListNode(3) ;
//        head.next.next.next.next = new ListNode(4) ;
        System.out.println(head.val);
        System.out.println();
          System.out.println(deleteDuplicates(head));

//
//        while (head != null){
//            System.out.println(head.val );
//            head.next = head ;
//        }
    }
}



