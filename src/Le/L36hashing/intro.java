package Le.L36hashing;
import java.util.HashMap;

public class intro {
    public static void main(String[] args) {
        
        // hashmap -->> O(1)


        // create    O(1)
        HashMap<String,Integer >  hm = new HashMap<>();

        // insert
        hm.put("India",100);
        hm.put("Us",50);
        hm.put("China", 50);

        System.out.println(hm);

        // get   O(1)
        

        //cotainskey - o(1);
//        System.out.println(hm.containsKey("India"));

        System.out.println(hm.containsValue(50));
        System.out.println(hm);
//        // remove
//        hm.remove("India");
//        System.out.println(hm.size());
//
//        System.out.println(hm);
//        System.out.println(hm.isEmpty());
//        hm.clear();
//        System.out.println(hm);



        
    }
}
