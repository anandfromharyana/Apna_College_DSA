package Le.L36hashing;

import java.util.*;

import java.util.ArrayList;
import java.util.List;

public class iterneray {
    public static boolean ugly(int n ){

        int t = n ;
        for(int i = 1 ; i < t ; i ++){
            if(n%2 == 0 ){
                n = n / 2 ;
            }else if (n%3 ==0){
                n = n / 3 ;
            }else if (n%5 == 0 ){
                n = n / 5 ;
            }
        }

        if(n != 1 ){
            return false ;
        }
        return true ;
    }


    public static int nthUglyNumber(int n) {
        if(n==1){
            return 1 ;
        }

        int x = 0;

        for(int i = 1 ; x <= n ; i ++){
            if(ugly(i)){
                System.out.println(i);
                x++;
            }
            if(x == n ){
                return i ;
            }
        }

        return x ;
    }

    public static int uglyget(int n){
        int x = 0 ;

        HashMap<Integer,Integer> hs = new HashMap<>();
        hs.put(1,1);


        for (int i = 1 ; i <= n ; i++){


        }
        return x ;
    }









    public static void main(String[] args) {
        System.out.println();
        System.out.println(nthUglyNumber(168));
        System.out.println(uglyget(10));


        /*
        List<List<String>> lis = new ArrayList<>();

        List<String> rt1 = new ArrayList<>();
        rt1.add("jammu");
        rt1.add("chandigarh");
        lis.add(rt1);

        lis.add(new ArrayList<>());
        lis.add(new ArrayList<>());

        lis.get(1).add("chandigarh");
        lis.get(1).add("delhi");
        lis.get(2).add("delhi");
        lis.get(2).add("pune");

        System.out.println(lis);
        TreeSet<String> from = new TreeSet<>();
        TreeSet<String> too = new TreeSet<>();

        for (int i = 0 ; i < lis.size(); i ++){
         //   System.out.println(i + " " + lis.get(i));
            from.add(lis.get(i).get(0));
            too.add(lis.get(i).get(1));
        }
        System.out.println(from);
        System.out.println(too);

        for(String fk : from){
            if (!too.contains(fk)){
                System.out.println(fk);
            }
        }

        for (String tk : too){
            if (!from.contains(tk)){
                System.out.println(tk);
            }
        }
        */

     }
}
