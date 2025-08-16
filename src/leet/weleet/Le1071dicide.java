package leet.weleet;

import java.util.*;

public class Le1071dicide   {

    public static String gcdOfStrings(String x, String y) {
        System.out.println(x +" " +y);

        String maxans = "";
        int a = x.length() ;
        int b = y.length() ;

        if (a==b ){
            if (x.equals(y))return x ;
        }

        String temp = "";
        if (a < b ){
            temp = x;
        }else {
            temp = y ;
         }


        LinkedHashSet<String> set = new LinkedHashSet<>();

        for (int i = 1 ; i <=temp.length();i++){
            set.add(temp.substring(0,i));
        }
        System.out.println(set);

        LinkedHashMap<String,Boolean> tx= new LinkedHashMap<>();
        LinkedHashMap<String,Boolean> ty= new LinkedHashMap<>();
        System.out.println();
        System.out.println();
        System.out.println();











        for (String k : set){

            int l = k.length();
            boolean check = true ;
            int i ;
            for ( i = 0 ; i < a-l+1 ; i=i+l){
                    System.out.println(i +" "+ x.substring(i,i+l)+" "+k);
                if (x.substring(i,i+l).equals(k)){
                  //    System.out.println(k);
                    tx.put(k,true);
                }else {
                    check = false ;
                }

                if (!check){
                    tx.put(k,false);
                    break;
                }
            }
            if (a!=i){
                tx.put(k,false);
            }
            System.out.println();
        }

        System.out.println();
        System.out.println();
        System.out.println();










        for (String k : set){

            int l = k.length();
            boolean check = true ;
            int i ;
            for ( i = 0 ; i <  b-l+1; i=i+l){
                System.out.println(i +" "+ x.substring(i,i+l)+" "+k);
                if (y.substring(i,i+l).equals(k)){
                    // System.out.println(k);
                    ty.put(k,true);
                }else {

                    check = false ;
                }

                if (!check){
                    ty.put(k,false);
                    break;
                }
            }
            if (i!=b){
                ty.put(k,false);
            }
            System.out.println();
        }


        System.out.println(tx);
        System.out.println(ty);



        for (String k : set){

            if (tx.get(k) && ty.get(k)){
                maxans = k ;
            }

        }

        return maxans;
    }



    public static void main(String[] args) {
        String str1 = "ABCABCAB", str2 = "ABC" ;
        System.out.println(gcdOfStrings(str1,str2));
    }
}
