package Le.wedone.Lect9;

import java.util.Scanner;

public class Incometax {
    public static void main(String[] args) {
        System.out.println(" Enter your income in rupees :");
        Scanner sc = new Scanner(System.in);

        float i = sc.nextFloat();

        if (i < 500000){
            System.out.println("Zero tax ");
        } else if ( i >=500000 && i <1000000) {
            System.out.println(i*20/100 + " rupees tax have to pay");

        }else{
            System.out.println(i*30/100+" rupees tax have to pay");
        }
    }
}
