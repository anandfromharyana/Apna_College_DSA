    // check that this number is a prime or not
package Le.wedone.Lect12;
import java.util.Scanner;

public class Prime {
    public static boolean prim(int a ){

        boolean c = true;
        int i = 2 ;
        while (i > a) {

            if (a % i == 0) {
                return false;
            }
            i++;

        }
        return true ;
    }

    public static boolean prime(int n ) {
        for (int i = 2 ;  i <= Math.sqrt(n) ; i++ ){
            if (n%i==0) {
                return false;
            }
        }
        return true ;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        System.out.println(prime(n));

        System.out.println(prim(n));

    }




}




//
//    public static void prime(int a){
//
//        if (a<0){
//            System.out.println("not applicable ");
//        } else if (a == 1 ){
//            System.out.println(" not a prime , not a composite" );
//        }
//
//        int i = 2 ;
//
//        while(a > i ){
//            if(a % i == 0){
//                System.out.println(" not prime");
//                i = a + 1;
//            }else i++;
//
//        }if (a == i ){
//            System.out.println(" prime ");
//        }
//    }
