package Practice.whatsapp.assi10;

import java.util.Scanner;

public class Nfibbonumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner( System.in);
        int n = sc.nextInt();
        int a = 0 ;
        int b = 1 ;
        int count = 2 ;
        System.out.println("Fibbonachi number aree");
        if (n ==0){
            System.out.println("0");
        } else if (n == 1 ) {
            System.out.println("1");

        }else{

        System.out.println( "0"+"\n1 ");
        while (count<=n) {
            int temp = b;
            b = a + b;
            a = temp;
            System.out.println(b);
            count++;
        }
        }
    }
}
