package leet.weleet;

import java.util.ArrayList;
import java.util.HashSet;

public class Le202happy {

    public static boolean isHappy(int n) {


        HashSet<Integer> hs = new HashSet<>();
        hs.add(n);

        while (n != 1){

            ArrayList<Integer> arrayList = new ArrayList<>();
            while (n>0){
             //   System.out.println(n%10);
                arrayList.add(n%10);
                n = n / 10 ;
            }

            int x = 0 ;

            for (int i = 0 ; i < arrayList.size();i++){
                x = x + arrayList.get(i)*arrayList.get(i);
            }

            n = x ;
            if (hs.contains(n)){
                return false;
            }
            hs.add(n);

        }





        return true ;
    }

    public static void main(String[] args) {
        System.out.println(isHappy(100));
    }
}
