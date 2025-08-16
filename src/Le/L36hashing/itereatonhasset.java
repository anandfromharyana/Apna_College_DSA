package Le.L36hashing;

import java.util.HashSet;
import java.util.Iterator;

public class itereatonhasset {

    public static void main(String[] args) {
        HashSet<Integer> itr = new HashSet<>();
        itr.add(1);
        itr.add(3);
        itr.add(5);
        itr.add(4);
        // unordered

        Iterator it = itr.iterator();

        while (it.hasNext()){
            System.out.println(it.next());
        }

        System.out.println();
        System.out.println(itr);
        System.out.println();

        for (Integer x : itr){
            System.out.println(x);
        }

    }
}
