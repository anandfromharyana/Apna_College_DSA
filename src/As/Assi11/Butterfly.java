package As.Assi11;

   public class Butterfly {
       public static void main(String[] args) {
           int x = 20;
           int n = x/2 ;

           for ( int i = n ; i >=0 ; i--) {

               for (int j = 1; j <=n- i; j++) {
                   System.out.print("* ");

               }

               for (int k = 1 ; k <= 2*i ; k++){
                   System.out.print("  ");

               }
               for (int l = 1 ; l<= n-i ; l++){
                   System.out.print("* ");
               }
               System.out.println();
           }

           for(int i = 0 ; i <= n; i++){

               for (int j = 1 ; j <= n-i; j++ ){
                   System.out.print("* ");
               }
               for (int k =  1 ; k <= 2*i  ; k++){
                   System.out.print("  ");

               }
               for (int l = 1 ; l <=n-i ; l++){
                   System.out.print("* ");
               }
                System.out.println();
           }
       }
   }




   //  solved by me for odd

//    public static void main(String[] args) {
//        int x = 9;
//        int n = x/2 ;
//
//        for ( int i = 1 ; i <=n ; i++ ) {
//
//            for (int j = 1; j <= i; j++) {
//                System.out.print("* ");
//
//            }
//
//            for (int k = 1 ; k < x - 2*i ; k++){
//                System.out.print("  ");
//
//            }
//            for (int l = 1 ; l<= i ; l++){
//                System.out.print("* ");
//            }
//            System.out.println();
//        }
//
//        for(int i = 0 ; i <= n; i++){
//
//            for (int j = 1 ; j <= n-i; j++ ){
//                System.out.print("* ");
//            }
//            for (int k =  1 ; k <= 2*i  ; k++){
//                System.out.print("  ");
//
//            }
//            for (int l = 1 ; l <=n-i ; l++){
//                System.out.print("* ");
//            }
//
//
//
//            System.out.println();
//        }
//    }
//}








// solo piraminds
//        int x = 8 ;
//        int y = x ;
//        int a = 1 ;
//
//     // part 1
//     for (int i = 1 ; i <= x/2 ; i++){
//
//         for ( int j = 1 ; j <=x; j++){
//
//             if (j == a || j == y ){
//                 System.out.print("* ");
//
//
//             }else {
//                 System.out.print("  ");
//             }
//
//
//         }
//         System.out.println();
//
//     }
//


//     int x = 4 ;
//     int p = x - 1 ;
//
//
//     // part 1
//     for (int i = 1 ; i <= x ; i++){
//         for ( int j = 1 ; j <=i; j++){
//             System.out.print("* ");
//         }
//         System.out.println();
//
//     }


//     // part 2
//        int m = x ;
//
//     for (int k = 1 ; k <= x ; k++){
//         for (int l = 1 ; l <= m ; l++){
//
//             System.out.print("* ");
//
//         }
//         m-- ;
//         System.out.println();
//     }
//
//     // part 3
//
//
//        for (int n = 1 ; n <= x ; n++){
//
//            for (int o = 1 ; o <= p ; o++){
//                System.out.print("  ");
//            }
//            for ( int q = 1 ; q <= x-p ; q++){
//                System.out.print("* ");
//
//            }
//            p--;
//            System.out.println();
//
//        }
