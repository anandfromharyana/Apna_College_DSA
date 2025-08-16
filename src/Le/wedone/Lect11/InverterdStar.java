package Le.wedone.Lect11;

import java.util.Scanner;

public class InverterdStar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = 4 ;

        for (int i = 1 ; i <= a; i++){
            for (int j = 1 ; j<= a - i +1 ; j++ ){
                System.out.print("* ");
            }System.out.println();
        }


    }
}
//



















//        System.out.println(" Terms and Conditions");
//
//        String a = "Promotional Content " ;
//        String b = " Misbehaving " ;
//        String c = " Stickers " ;
//        String d = " Unwanted Disturbance " ;
//        String e = "Unwanted Information " ;
//
//        char you =  sc.nextLine().charAt(0) ;
//
//        if (you == 'a' || you == 'b' || you == 'c' || you == 'd'|| you == 'e'){
//            System.out.println(" You will be Removed ");
//
//        } else {
//            System.out.println(" You can ask and send related question to java Dsa ");
//        }
//    }
//}
