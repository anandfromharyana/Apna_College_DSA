package leet.weleet;

import java.util.ArrayList;
import java.util.Arrays;

public class Le821shortest {

    public static int[] shortestToChar(String s, char c) {
        int[] arr = new int[s.length()];
        ArrayList<Integer> Arr = new ArrayList<>();

        for (int i = 0 ; i < arr.length;i++){
            if (s.charAt(i) == c ){
                Arr.add(i);
                arr[i] = i ;
            }else {
                arr[i] = -1 ;
            }
        }

        // Print
        for (int i = 0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();


        int lrr[]  = new int[arr.length];
        for (int i = 0; i<arr.length;i++){

            lrr[i] = arr[i];
        }

        // print
        for (int i = 0; i<arr.length;i++){
            System.out.print(lrr[i]+" ");
        }
        System.out.println();

        int dl = 0 ;
        int carray = Arr.get(dl) ;



        for (int i = 0 ; i <arr.length;i++){
            if ( -1 != arr[i] && dl <= Arr.size() ){
                carray = Arr.get(dl);
                dl++;
            }

            arr[i] = Math.abs(carray-i);

        }

        //print
        for (int i = 0; i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();


        int ld = Arr.size()-1 ;
        int laary = Arr.get(ld) ;

        for (int i = lrr.length-1 ; i >=0 ;i--){
            if (-1!= lrr[i] && ld>=0){
                laary = Arr.get(ld);
                ld--;
            }
            lrr[i] = Math.abs(laary-i);
        }

        // print
        for (int i = 0; i<arr.length;i++){
            System.out.print(lrr[i]+" ");
        }
        System.out.println();

        int result[] = new int[arr.length];

        for (int i = 0 ; i <arr.length ; i++){

            result[i] = Math.min(lrr[i],arr[i]);

        }

        System.out.println();

        return result;

    }






    public static void main(String[] args) {
        String s = "cizokxcijwbyspcfcqws";
        char c = 'c' ;

        int[] x = shortestToChar(s,c);
        for (int i = 0; i<x.length;i++){
            System.out.print(x[i]+" ");
        }

    }
}


//int[] arr = new int[s.length()];
//        ArrayList<Integer> Arr = new ArrayList<>();
//
//        for (int i = 0 ; i < arr.length;i++){
//            if (s.charAt(i) == ch ){
//                Arr.add(i);
//                arr[i] = i ;
//            }else {
//                arr[i] = 0 ;
//            }
//        }
//
//
//        int lrr[]  = new int[arr.length];
//
//
//        for (int i = 0; i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//            lrr[i] = arr[i];
//        }
//        System.out.println();
//
//        int dl = 0 ;
//        int carray = Arr.get(dl) ;
//
//
//        for (int i = 0 ; i <arr.length;i++){
//
//
//             if (0 != arr[i] && dl < Arr.size() ){
//                 carray = Arr.get(dl);
//                 dl++;
//            }
//
//            arr[i] = Math.abs(carray-i);
//
//        }
//        for (int i = 0; i<arr.length;i++){
//            System.out.print(arr[i]+" ");
//
//        }
//        System.out.println();
//        System.out.println("do");
//
//
//        int ld = Arr.size()-1 ;
//        int laary = Arr.get(ld) ;
//
//        for (int i = lrr.length-1 ; i >=0 ;i--){
//            if (0!= lrr[i] && ld>=0){
//                laary = Arr.get(ld);
//                ld--;
//            }
//
//            lrr[i] = laary-i;
//
//        }
//        for (int i = 0; i<arr.length;i++){
//            System.out.print(lrr[i]+" ");
//
//        }
//
//
//
//
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        System.out.println();
//        return arr;