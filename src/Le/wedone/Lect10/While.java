package Le.wedone.Lect10;

import java.util.Scanner;

public class While {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count  = 1 ;
//
//        while (count<10){
//            System.out.println("+");
//        }

        while (count<=n){
            System.out.println(count);
            count++;
        }
    }
}
