package As.A27Stacks;

import java.util.LinkedList;
import java.util.Stack;

public class palindorme {

    public static void ckeckplan(LinkedList<Character> c  ){
//        Stack<Character> s = new Stack<>();
//
//        while ( !c.isEmpty()){
//            s.add(c.peek());
//            c.pop();
//        }
        boolean res = true ;

        char x = c.peekLast() ;
        char y = c.peekFirst() ;

        while (  x == y   ){
            c.pollFirst();
            c.pollLast();

            if ( !c.isEmpty()){
                x = c.peekLast() ;
                y = c.peekFirst() ;
            }else {
                System.out.println(true);
                return;
            }
        }



        System.out.println(false);


    }

    public static void main(String[] args) {
        LinkedList<Character> l = new LinkedList();
        l.add('a');
        l.add('b');
        l.add('b');
        l.add('c');
        l.add('b');
        l.add('b');
        l.add('a');
//        System.out.println(l.peekLast());
//        System.out.println(l.peekFirst());
//        System.out.println();
//
//        l.pollFirst();
//        l.pollLast();
        System.out.println(l);
//        System.out.println(l.peekLast());
//        System.out.println(l.peekFirst());



        ckeckplan(l);

    }
}
