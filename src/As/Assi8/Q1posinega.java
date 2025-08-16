package As.Assi8;

import java.util.Scanner;

public class Q1posinega {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("input a no.");

        int x = sc.nextInt();

        if (x>=0){
            System.out.println(" it is a positive no. ");
        }else {
            System.out.println("it is a negative no.");
        }

    }
}
