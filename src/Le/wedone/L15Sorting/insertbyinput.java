package Le.wedone.L15Sorting;

import java.util.Scanner;

public class insertbyinput {
    // if we have to insert an element in th array then we have to input something
    //

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();  // x is the inserted element

        int sorted [] = {3,4,5,7,8};
        int ls = sorted.length  ;


        int aray[] =   new  int[ls+1];
        int la = aray.length -1 ;

        for (int i = 0 ; i <= aray.length-1 ; i++) {

            if (i == aray.length -1 ){
                aray[i] = x ;
                break;
            }
            aray[i] = sorted[i] ;
        }

        for (int i = 1 ; i <=aray.length - 1 ; i++){
            int curr = aray[i] ;
            int prev = i-1 ;

            while (prev>=0 && aray[prev]  > curr ){
                aray[prev+1] = aray[prev] ;
                prev -- ;

            }

            aray[prev+1] = curr ;

        }


        for (int i = 0 ; i <= la ; i++){
            System.out.println(aray[i]);
        }

    }
}











//        int newa[] = new int[sorted.length    ] ;
//        int nn = 0 ;
//        for (int i = 0 ; i <=newa.length-1 ; i ++){
//
//            if (nn==0 ){
//                if (x <= sorted[i]){
//                    newa[i] = x ;
//                    nn = 1;
//                }
//
//            }else {
//                newa[i] = sorted[i+nn];
//            }



//            if (sorted[i] >= x){
//
//                if (nn != 0){
//                    continue;
//                }
//                newa[i] = x ;
//                nn++;
//                i--;
//
//            }else {
//                newa[i] = sorted[i+nn] ;
//
//            }
      //  }
