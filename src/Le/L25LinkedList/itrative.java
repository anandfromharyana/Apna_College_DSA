package Le.L25LinkedList;

import java.util.LinkedList;

public class itrative {



    public static void main(String[] args) {
        LinkedList <String> lk  = new LinkedList();

        lk.add("1");
        lk.add("Anand ")    ;
        lk.add("is ");
        lk.add("My name ");
        lk.pollLast();

        System.out.println(lk);
    }
}
