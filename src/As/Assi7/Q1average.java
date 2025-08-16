package As.Assi7;

import java.util.Scanner;

public class Q1average {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println(" input three numbers  :");

        float a = sc.nextInt();
        float b = sc.nextInt();
        float c = sc.nextInt();

       float average = (a+b+c)/3 ;

        System.out.println( "The average of the numbers is = " + average);
    }
}
