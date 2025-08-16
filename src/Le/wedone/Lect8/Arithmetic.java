package Le.wedone.Lect8;

import java.util.Scanner;

public class Arithmetic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a = sc.nextInt();
        double b = sc.nextInt();

//        binary operators

        System.out.println(" Addition : "+a+b);
        System.out.println("Subtraction : " + (a-b));
        System.out.println( "multiplication :  "+a*b);
        System.out.println(  "division  " + a/b);
        System.out.println("remainder :" + a%b);
    }


}
