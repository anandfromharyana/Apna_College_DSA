package Le.L24arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class clasrom {
    public static void main(String[] args) {
        ArrayList<Integer> ary = new ArrayList<>();
//        ArrayList<String> strr = new ArrayList<>();
//        ArrayList<Boolean> bol = new ArrayList<>();

        ary.add(101);
        ary.add(20);
        ary.add(3); // o(1)
        ary.add(2,5); // o(n)
        System.out.println(ary);
        System.out.println(ary.get(3)); // o(1)

        ary.remove(2); // o(n)
        System.out.println(ary);

        ary.set(2,100); // o(n)
        System.out.println(ary);

        System.out.println(ary.contains(4)); // o(n)


// size function
//        System.out.println(ary.size());
//
//        for (int i = 0 ; i < ary.size(); i++){
//            System.out.print(ary.get(i));
//        }

        // swaping
//        int temp = ary.get(1);
//        ary.set(1,ary.get(2));
//        ary.set(2,temp);
//        System.out.println(ary);

        System.out.println(ary);
        Collections.sort(ary); // ascending order
        System.out.println(ary);

        Collections.sort(ary,Collections.reverseOrder());  // comparator - fnx logic   ; by default logics
        System.out.println(ary);

    }
}
