package Le.wedone.Lect10;

import java.util.Scanner;

public class Primecheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the number :");
        int n = sc.nextInt();

        double s = Math.sqrt(n) ;


        for (int i = 2 ; i<=n ; i++){


            if (n%i==0){

                if (i != n ){
                    System.out.println("non prime or composite");
                    break;

                }else {
                    System.out.println(" prime ");
                }
            }
        } System.out.println(s);
    }
}
//            if (n%i!=0){
//                System.out.println("not prime");
//            }else {
//                System.out.println("prime");
