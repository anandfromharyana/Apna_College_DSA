package Le.L28Queue;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

public class DEQue {  // double ended queue

    public static void main(String[] args) {
        Deque<Integer> dq = new LinkedList<>();
        dq.addFirst(1);
        dq.addFirst(2);

        dq.addLast(3);
        dq.addLast(4);

        System.out.println(dq);
        dq.removeFirst();
        System.out.println(dq);
        dq.removeLast();
        System.out.println(dq);

        System.out.println(dq.getLast());
        System.out.println(dq.getFirst());
    }
}
