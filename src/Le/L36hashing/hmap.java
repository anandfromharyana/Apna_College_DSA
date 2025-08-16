package Le.L36hashing;

import java.util.HashMap;
import java.util.HashSet;

// lambda = n/N     <<<--- constant value
// to put value
//    < >     <<------ geniric : can able any type of parameter

public class hmap {
    public static void main(String[] args) {

        HashMap<String,Integer> hm = new HashMap<>();
        hm.put("anand",1)   ;

        int i = hm.hashCode();

//        hm = () i ;
        System.out.println();
        System.out.println(i);
    }
}
