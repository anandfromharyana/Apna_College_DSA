package Le.L36hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class itratehm {

    public static void main(String[] args) {

        // entery set /
        

        HashMap<String,Integer > hm = new HashMap<>();


        // insert

        hm.put("Us",50);
        hm.put("India",100);
        hm.put("China",150);


        Set<String> keys = hm.keySet();

        System.out.println(keys);
        System.out.println(hm);
        System.out.println(hm.entrySet());
        System.out.println(hm.keySet());

        for(String k : keys){
            System.out.println(k+" " +hm.get(k));
        }


    }
}
