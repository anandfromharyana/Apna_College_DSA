package Le.wedone.Lect10;

import java.util.Scanner;

public class Multile10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = 1 ;


        while (a>0){

            a = sc.nextInt();

            if (a%10==0){
                System.out.println(a);
                break;
            }
        }
    }
}
