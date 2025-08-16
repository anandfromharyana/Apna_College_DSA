package As.Assi10;
// write a program that reads the set of integers and add the find the sum of even integers and odd integers

import java.util.Scanner;

public class SetofIntegers {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the Integers");
        int a = sc.nextInt();

        int even = 0 ;
        int odd =  0 ;
        while (a>=0) {
            if (a % 2 == 0) {
                even = even + a;
                System.out.println("sum of even : " + even);
                a = sc.nextInt();

            } else {
                odd = odd + a;
                System.out.println("sum of odd : "+ odd);
                a = sc.nextInt();
            }

        }

    }
}




//        int b = sc.nextInt();
//        int c = sc.nextInt();
//        int d = sc.nextInt();
//        int e = sc.nextInt();
//        int f = sc.nextInt();
//
