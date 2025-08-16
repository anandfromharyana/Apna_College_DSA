package Le.wedone.L14Arrays;

import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        int marks[] = new int[4];

        int number[] = {1 , 3 ,4 } ;
        Scanner sc  = new Scanner(System.in);

        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();
        marks[3] = sc.nextInt();

        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);


        System.out.println( " Average" +(marks[1]+marks[0]+marks[2]+marks[3]) / marks.length );

    }
}
