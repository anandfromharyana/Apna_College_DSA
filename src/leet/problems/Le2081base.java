package leet.problems;

import java.util.ArrayList;
import java.util.Base64;
import java.util.stream.BaseStream;

public class Le2081base {



    public static long kMirror(int k, int n) {
        long sum = 0 ;

        ArrayList<Integer> arrayList = new ArrayList<>();
        int count  = 1;

        while (arrayList.size() < 30){

            String st = ""+count;
            StringBuilder tss = new StringBuilder(st);
            String trmp = tss.reverse().toString();

            if (st.equals(trmp)) {
                System.out.println (count);
            }

//
//            String  str = Integer.toString(count,k);
//            StringBuilder stringBuilder = new StringBuilder();
//            stringBuilder.append(str);
//            stringBuilder.reverse();
//
//
//             if (st.equals(trmp) &&  stringBuilder.toString().equals(str) ){
//                System.out.println (count);
                arrayList.add(count);
//            }

            count++;
        }

        for (int i = 0; i < arrayList.size(); i++) {
            sum = sum + arrayList.get(i);
        }

        System.out.println();
        return sum ;
    }

    private static boolean isPalindrome(String s) {
        StringBuilder tss = new StringBuilder(s);
        String trmp = tss.reverse().toString();


        return s.equals(trmp);
    }



    public static void main(String[] args) {
        System.out.println(kMirror(5,20));

    }
}




//
//public static long kMirror(int k, int n) {
//    long sum = 0 ;
//
//    ArrayList<Integer> arrayList = new ArrayList<>();
//    int count  = 1;
//
//    while (arrayList.size() < n){
//
//        String st = ""+count;
//        StringBuilder tss = new StringBuilder(st);
//        String trmp = tss.reverse().toString();
//        if (st.equals(trmp) && isMirror(k,count) ){
//            System.out.print (count);
//            arrayList.add(count);
//            System.out.println();
//        }
//
//        count++;
//    }
//
//    for (int i = 0; i < arrayList.size(); i++) {
//        sum = sum + arrayList.get(i);
//    }
//
//    return sum ;
//}
//
//private static boolean isMirror(int k , int count) {
//
//    String  str = "";
//
//    while (count > 0){
//
//        str= str + (count%k);
//        count = count / k ;
//    }
//
//
//    StringBuilder stringBuilder = new StringBuilder();
//    stringBuilder.append(str);
//    stringBuilder.reverse();
//
//    System.out.print (stringBuilder+"  ");
//    return stringBuilder.toString().equals(str)  ;
//}
