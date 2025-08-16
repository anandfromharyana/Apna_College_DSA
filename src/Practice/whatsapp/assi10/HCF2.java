package Practice.whatsapp.assi10;
// find HCF of two numbers


//    use list  ?

import java.util.Scanner;

      public class HCF2 {

          public static int factor1(int no1 ){
              int i ;
              for (  i = 2 ; no1 != 1 ; i++){

                  if (no1 % i == 0 ) {
                      System.out.print(i+" ");
                      no1 = no1 / i;
                      i = i - 1;
                  }
              }
              System.out.println();
              return i ;

          }
          public static int factor2(int no2 ){
              int j ;
              for (  j = 2 ; no2 != 1 ; j++){

                  if (no2 % j == 0 ) {
                      System.out.print(j + " ");
                      no2 = no2 / j;
                      j = j - 1;

                  }
              }
              System.out.println();
              return j ;

          }

          public static void compare( int x , int y ){

              int hcf = 1 ;

              int i = 2 ;
              int limit = x ;           //|| y ;
              while ( i<limit ) {
                  if (x % i == 0 && y % i == 0) {

                      hcf = hcf * i;

                      x = x / i;
                      y = y / i;

                      i--;

                  }
                  i++;

              }

              System.out.println(hcf);

















//              factor1(x);
//              factor1(y);

//              if (factor1(x) == factor2(y)){
//                  System.out.println();
//              }
//              else {
//                  System.out.println(factor1(x) - factor2(y));
//              }

          //    int f = factor1(x) - factor2(y) ;

          }



          public static void main(String[] args) {
              int a = 19 ;
              int b = 20 ;

              factor1(a);
              factor2(b);

              compare(a,b);




          }
      }















































//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        //int n = sc.nextInt();
//        int n = 32;
//        int counter = 1 ;
//
//        int d = 2 ;
//
//
//        while (2<=d && d<=n){
//            if (n % d ==0 ){
//                System.out.println(d);
//            }else {
//            d++;
//            }
//        }
//
//    }
//}
