package Le.wedone.Lect6;

import java.util.Scanner;

public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int a = 2 ;

        while(n > a ){
            if(n % a == 0){
                System.out.println(" not prime");
                a = n + 1;
            }else a++;

        }if (n == a ){
            System.out.println(" prime ");
        }

    }
}
