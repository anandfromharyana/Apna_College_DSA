package leet.weleet;

import javax.swing.plaf.synth.SynthTabbedPaneUI;
import java.util.*;

public class Le143linkedlist {
    public static class ListNode{
        int val ;
        ListNode next ;
        ListNode(){

        }

        ListNode(int val){
            this.val = val ;
        }
        ListNode(int val , ListNode next){
            this.val = val ;
            this.next = next ;

        }
    }

//    public static ListNode rec(ListNode tail ){
//        if (tail == null){
//            return null ;
//        }
//        System.out.println(tail.val);
//        tail.next = tail ;
//
//        return rec(tail);
//    }


    public static ListNode reorder(ListNode head){
        ListNode dummy = head ;
        ListNode t = dummy ;
        Deque<Integer> adq = new LinkedList<>();

        while (dummy != null){
            adq.add(dummy.val);
            dummy = dummy.next;
        }


        while ( !adq.isEmpty()){
            dummy = new ListNode(adq.removeFirst());
            dummy.next = new ListNode(adq.removeLast());
            dummy = dummy.next.next ;
        }



        return t ;



    }



    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next= new ListNode(3);
        head.next.next.next= new ListNode(4);
        head.next.next.next.next= new ListNode(5);
//        head.next.next.next.next.next= new ListNode(6);

        ListNode temp = head ;

        while (temp != null){
            System.out.print(temp.val+"->>");
            temp = temp.next ;
        }
        System.out.println();


        ListNode res = reorder(head);
        System.out.println();
        while (res != null){
            System.out.print(res.val+"-->");
            res = res.next ;
        }

    }
}


// Queue<Integer> q = new LinkedList<>();
//        int count = 0 ;
//         while (head != null){
//             count++;
//            q.add(head.val);
//            head = head.next ;
//        }
//        System.out.println();
//
//        Queue<Integer> x = new LinkedList<>( );
//        Queue<Integer> y = new LinkedList<>( );
//
//        int size = q.size();
//
//        for (int i = 0 ; i <= size/2 ; i++){
//            x.add(q.remove() );
//        }
//
//        Stack<Integer> s = new Stack<>();
//        while (!q.isEmpty()){
//            s.push(q.peek());
//            q.remove();
//        }
//        while (!s.isEmpty()){
//            q.add(s.peek());
//            s.pop();
//        }
//
//        for (int i = 0 ; i < size ; i++){
//            if (i%2 == 0 ){
//                y.add(x.remove());
//            }else {
//                y.add(q.remove());
//            }
//        }
//
//         for (int i = 1 ; i <= count ; i++){
//             int yy = y.element().intValue();
//             System.out.println( yy);
//             head = new ListNode(yy);
//             y.remove();
//             head = head.next ;
//        }
//
//        return head ;

//




/*

            if (head.next == null ){
                break;
            }
            s.push(head.val);
            head = head.next ;
            System.out.print("one"+ s.peek());

//            if ( head.next.next== null){
//                break;
//            }
            t.push(head.next.val);
            head = head.next;
            System.out.print("two"+t.peek());






        Queue<Integer> q = new LinkedList<>();

        while (head == null){
            q.add(head.val);
            head = head.next ;
        }
        ListNode re = new ListNode();


        while ( q.peek() != null){
            re = q.
            q.remove();
            re = re.next ;
        }

        return re ;
 */












//ListNode real = head ;
//
//         Stack<Integer> s = new Stack<>();
//         Stack<Integer> rs = new Stack<>();
//         Stack<Integer> t = new Stack<>();
//         Stack<Integer> rt = new Stack<>();
//
//
//         ListNode ans = new ListNode();
//
//
//        while (head != null){
////            s.push(head.val);
//            System.out.println(s.push(head.val));
//            head = head.next ;
//
//            if (head == null){
//                break;
//            }
//
//            t.push(head.val);
////            System.out.println(t.push(head.val));
//            head = head.next;
//
//        }
//        System.out.println(head);
//
//
//        Stack<Integer> sc = new Stack<>();
//        while (!sc.isEmpty() ){
//            System.out.println(rs.push(sc.peek()));
//            sc.pop() ;
//        }
//
//        Stack<Integer> tc = new Stack<>();
//        while (!tc.isEmpty()){
//            System.out.println(rt.push(tc.peek()));
//            tc.pop() ;
//        }
//
//
//        while (rs.isEmpty() && t.isEmpty()){
//            ans.val = rs.peek();
//            ans.next.val = t.peek() ;
//            ans = ans.next.next ;
//            rs.pop();
//            t.pop();
//        }
//
//        return ans;
//
//    }














// ListNode hans = head ;
//
//
//        Deque<Integer> newhead = new LinkedList<>();
//        Stack<Integer> nst = new Stack<>();
//        while (hans != null){
//            int x = hans.val ;
//            newhead.addLast(x);
//            hans= hans.next ;
//
//        }
//        System.out.println();
//
//
//        while (!newhead.isEmpty()){
//            nst.push(newhead.removeFirst());
//
//            if (newhead.isEmpty()){
//                break;
//            }
//            nst.push(newhead.removeLast());
//        }
//
//        ListNode ans = new ListNode();
//        while (!nst.isEmpty()){
//            ans = new ListNode(nst.pop()); //nst.pop().intValue();
//            ans = ans.next;
//        }
//
//
//
//        return ans ;