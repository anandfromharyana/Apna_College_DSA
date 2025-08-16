package Le.L28Queue;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class interleave {
    public static Queue<Integer> interl(Queue<Integer> q ){
         Queue<Integer> x = new LinkedList<>( );
         Queue<Integer> y = new LinkedList<>( );
         int size = q.size();
         System.out.println(size);

         for (int i = 1 ; i <= size/2 ; i++){
             x.add(q.remove() );
         }

//        Stack<Integer> s = new Stack<>();
//
//        while (!q.isEmpty()){
//            s.push(q.peek());
//            q.remove();
//        }
//
//        while (!s.isEmpty()){
//            q.add(s.peek());
//            s.pop();
//        }

        System.out.println(x.size()+"X");
        System.out.println(q.size()+"q");

         while (  !q.isEmpty()){
             if (!x.isEmpty()){
                 y.add(x.remove());
             }


             y.add(q.remove());

         }

        while (!y.isEmpty()){
            System.out.print(y.remove()  +" ");

        }
          return y ;


    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList();
        Queue<Integer> s = new LinkedList();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        q.add(7);
        q.add(8);
        q.add(9);
        q.add(10);
        q.add(11);
        System.out.println(q.size());
        System.out.println(q.peek()+"peek");

        interl(q);


    }
}
