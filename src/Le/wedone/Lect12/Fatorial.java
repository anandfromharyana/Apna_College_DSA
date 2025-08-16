package Le.wedone.Lect12;

import java.util.Scanner;

public class Fatorial {
    public  static  int Factor(int a ) {

        int mul = a  ;

        while (a-1 > 0) {

            int i = mul*(a-1);
            mul = i ;
            a--;
        }
         return mul;
   }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();



        System.out.println(Factor(n));


            }
}
