package Le.wedone.Lect12;
import java.lang.Math;
import java.util.Scanner;

public class BintoDec {

    public static int count(int bin) {
        int count = 1;
        int rem = 0;

        for (int i = 1; bin > 1; i++) {

            rem = bin % 10;
            bin = bin / 10;
            count++;

        }

        return count ;

    }

    public static int bin(int b) {

        int dec = 0;
        int l = count(b) - 1 ;

        for (int i = 0 ; i <= l ; i++) {

            int r = b%10 ;

            double x = 2 ;
            double y = i ;


           r =  (int)Math.pow(x,y)  * r ;
            dec = dec + r ;

            b = b/ 10 ;

        }

        return  dec;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Please Enter the BINARY number : ");

        int binary = sc.nextInt() ;
        System.out.println( "The total number in binary number is : "+count(binary));
        System.out.println("The decimal form is : "+bin(binary));


    }

}
