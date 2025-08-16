package Le.L36hashing;

import java.util.Iterator;
import java.util.LinkedHashSet;

public class Linkedhassetsss   {

    public static void main(String[] args) {
        LinkedHashSet<Integer> ii = new LinkedHashSet<>();

        ii.add(2) ;
        ii.add(32) ;
        ii.add(23) ;
        ii.add(26) ;
        ii.add(24) ;

        System.out.println(ii);
        ii.remove(2);
        System.out.println(ii);
        Iterator iterator = ii.iterator();

        while (iterator.hasNext()){
            System.out.println(iterator.next());
        }
    }
}
