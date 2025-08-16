package leet.weleet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Le2807divisiors {

    public static ListNode insertGreatestCommonDivisors(ListNode head) {

        ListNode dummy = new ListNode();
        ListNode ans = dummy;

        dummy.val = head.val ;
       while (head.next != null){

            int a = head.val ;
            int b = head.next.val ;
            int result = Math.min(a,b);
            while (result > 0) {
                if (a % result == 0 && b % result == 0) {
                    break;
                }
                result--;
            }
//
//           System.out.println(a);
//           System.out.println(result);
//           System.out.println(b);
//           System.out.println();
//           System.out.println();


           dummy.next = new ListNode();
           dummy = dummy.next;
           dummy.val = result ;

           dummy.next = new ListNode();
           dummy = dummy.next;
           dummy.val = b ;

            head = head.next ;
       }

        return ans ;

    }

    public static void main(String[] args) {

          ListNode head = new ListNode(18);
          head.next = new ListNode(6);
          head.next.next = new ListNode(10);
          head.next.next.next = new ListNode(3);

        ListNode tt = insertGreatestCommonDivisors(head);

        while (tt!= null ){
            System.out.println(tt.val );
            tt = tt.next ;
        }

 

    }

}

//
//class ListNode {
//
//    int val;
//    ListNode next;
//    ListNode() {
//
//    }
//    ListNode(int val) {
//        this.val = val;
//    }
//
//    ListNode(int val, ListNode next) {
//        this.val = val;
//        this.next = next;
//    }
//
//}






//
////
//int size = 0 ;
//
//ListNode temp = ead;
//
//ListNode head = ead;
//ArrayList<Integer> hrr = new ArrayList<>();
//
//
//        while ( temp!=null ){
//        hrr.add(temp.val);
//size++;
//temp = temp.next;
//
//        }System.out.println(size);
//
//int arr[] = new int[size-1 ];
//int compare = 0 ;
//
//int n = 0 ;
//ListNode ll = new ListNode();
//        while (  head.next != null  ){
//
//int a = head.val  ;
//int b = head.next.val;
//
//int small = Integer.min(a,b) ;
//int great = Integer.max(a,b) ;
//            System.out.println(a+" "+b);
//
//            for (int i = small ; i >  0  ; i--){
//
//        if ( great % i == 0  ){
//        if (small%i == 0 ){
//n = i ;
//i = 0;
//        }
//        }
//
//        }
//        System.out.println(" "+ n+" ");
//arr[compare] = n ;
//compare++;
//
//head = head.next ;
//        int hont = 0 ;
//        while (head != null ){
//
//            hrr.add(head.val);
//            head = head.next;
//
//
//            hrr.add(arr[hont]);
//            hont++;
//        }

//        System.out.println(hrr);
//
//        return temp;