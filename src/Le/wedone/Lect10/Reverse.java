package Le.wedone.Lect10;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int rev = 0;

//        while (n >= 1){
//
//            int r = n % 10 ;
 //
//            n = n / 10 ;
//
//            rev = rev*10 + r ;
//
//

   //     }System.out.println(rev);

        for (int i = 0 ; 1<= n ;i++ ){
            int r = n%10 ;
             n /=10;

               rev =  rev*10 + r ;

            System.out.println(rev);

        }
    }
}
