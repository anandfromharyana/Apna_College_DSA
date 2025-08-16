package As.Assi10;

import java.util.Scanner;

// Multiplication Table of a number given by the user
 public class Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number for multiplication table : ");
        int n = sc.nextInt();

        System.out.println("Table of " + n + " is :- ");
        int i = 0 ;

        for (  i = 1 ; i<=10 ; i++){
            System.out.println(n + " * "+ i + " = " + n*i );
        }
        System.out.println(i);
    }


}

