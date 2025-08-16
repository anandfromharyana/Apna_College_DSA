package Le.wedone.L14Arrays;


public class ufrain3 {


    public static void trap(int roof [] ){

        int l = roof.length - 1 ;
        int vol = 0 ;


        for (int i = 1 ; i <= l  ; i++  ){

            if (roof[i-1] > roof[i]){

                int a = roof[i-1] ;
//                int x = 0 ;
//                  i = x ;
//                System.out.println(roof[x]);

                for (int j = i  ; j <= l  ; j++ ){   //a <= roof[j]

                    if (a <= roof[j]){

                        int n = 1 ;

                        for (int k = j-1 ; k >= i ; k--){

                         //   if(i!= k){
                                vol = vol + (a - roof[k] );
                                n++ ;
                          //  }



                                if(k == i){        //roof[k] - a == 0
                                i = i + n ;

                            }
                        }
                    }
                }
            }
        }
                System.out.println("volume of rainwater : " + vol);
    }


    public static void main(String[] args) {
        int tri[] = {2,3,4,4,3,1,2,1,5,3,6,5,3,2,3,2,1} ;
        int height[] = {4,2,0,6,3,2,5 };

        int sample [] = { 7,4,3,2,4,5,2,5,3,3,3,5,6,5,4,3,1,3,2};

        trap(sample);

//




    }

}


//  int a = tri[3] ;

//   System.out.println(a);

// end(tri);







//
////    public static void end( int arry []){
////
////        int limit = arry.length -1 ;
////        int y = 0 ;
////        int end = 0 ;
////
////        for (int i = limit ; i >= 0 ; i --){
////
////            if (arry[i] > arry[i-1]){
////                end = i ;
////                y = arry[i];
////                break;
////            }
////
////        }
////
////
////    }
//
//
//
//    public static void trap(int roof[]){
//        int limit = roof.length - 1 ;
//
//        int x = 0 ;   // starting point
//        int y = 0 ;   // ending point
//        int start = 0 ;  // index of x
//        int end = 0 ;   // index of y
//
//        int b = 0 ;   // may be helpful
//
//        int vol = 0 ;
//
//
//        for (int i = limit ; i >= 0 ; i --){
//
//            if (roof[i] > roof[i-1]){
//                end = i ;
//                y = roof[i];
//                break;
//            }
//
//        }
//
//        for (int i = 1 ; i <= end ; i++){
//
//
//
//            if (roof[i-1] > roof[i]){
//
//                if (i == end ){
//
//                    if (roof[i- 1] <= roof[end]){
//
//                        x = roof[i-1] ;
//                        start = i -1 ;
//                        break;
//                    }
//
//                }
//
//                for (int j = i +1 ; roof[i-1] <= roof[j] ; j++ ){
//
//                    if ( roof[i-1] <= roof[j]){
//                        x = roof[i-1] ;
//                        start = i-1 ;
//
//                        b =roof[j] ;   //  may be helpful
//
//
//                        break;
//                    }
//                }
//
////                if (start > 0){
////                    break;
////                }
//
//
//            }
//        }
//
//
//        System.out.println(x );
//
//        System.out.println(start);
//
//    }
