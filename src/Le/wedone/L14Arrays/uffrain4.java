package Le.wedone.L14Arrays;
public class uffrain4 {
    public static void aarea(int[] roof){
        int l = roof.length - 1 ;
        int vol = 0 ;
        int x = 0 ;


    //    if (l>2){
           for (int i = 1 ; i <= l ; i ++){
               int a = roof[i-1] ;
               int b = roof[i] ;
               if (a > b ){
                   for (int  j = i ; j <= l ; j++) {
                       if (a <= roof[j]){
                           int n = 1 ;
                           for (int k = j-1 ; i<=k ; k--){
                               vol = vol + a - roof[k];
                               if (k == i){
                                   i = i + n   ;  //  why -1 ?
                                   break;
                               }
                               n++;
                           }
                       } else if (a > roof[j]) {
                           x = 0 ;
                           for (int m = i+1 ; m <=l ; m++){
                               if (x < roof[m]){
                                   x = roof[m] ;
                                   break;
                               }
                           }
                           int s = 1;
                           for (int y = i ; y <=l ; y++){

                               if (x - roof[y] <= 0) {
                                   i = i + s - 1 ;
                                   break;
                               }
                               else {
                                   vol = vol + x - roof[y];
                               }
                               s++;
                           }
                       }
                   }
               }
           }
   //    }
        System.out.println( "the total volume covered by the array buildings is : " +vol + " units ");
    }

    public static void main(String[] args) {
         int samu [] = { 2,3,4,4,3,1,2,1,5,3,6,5,3,2,3,2,1 };

        //int sample [] = { 7,4,3,2,4,5,2,5,3,3,3,5,6,5,4,3,1,3,2};
        //int anand[] = { 8,6,3,2,3,4,3,5,6,3,3,2,1,0,3,7,5,4,3,4};

      //  int apna[] = {4,2,0,6,3,2,5 };
      //  int ana[] = { 4,2,6,1};
        int height[] = {0,1,0,2,1,0,1,3,2,1,2,1};

        aarea(height);
       // aarea(samu);

//        aarea(sample);
//        aarea(anand);
//        aarea(apna);
//        aarea(ana);
    }

}


//
//         ternary operator
//
//        int a = 0 ;
//         a =  1  >= roof[4] ? 100 : 11 ;
//
//        System.out.println(a);



//     2nd largest
///   int l = sample.length -1 ;
////        int x = 0 ;
////
//        for (int m = 1 ; m <=l ; m++){
//
//            if (x < sample[m]){
//                x = sample[m] ;
//             }
//
//        }
////        System.out.println(x);



//        for (int li = l ; li > 0 ; li--){
//            if (roof[li] > roof[li-1] ){
//                l = li ;
//            }
//        }
//

//
//else if (l == 2) {
//        if (roof[0] > roof[2]){
//        vol = roof[2] - roof[1] ;
//        }else {
//        vol = roof[0] - roof[1] ;
//        }
//
////        }else {
////            System.out.println(" not applicable");
////            vol = 0 ;