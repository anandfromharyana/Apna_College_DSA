package As.Assi10;

import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // factorial
        int a = 1 ;

        while (n>0){
            a = a * n ;
            n--;
        }
        System.out.println(" factorial of the given number is : "+a);
    }
}
