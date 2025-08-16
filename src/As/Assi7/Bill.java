package As.Assi7;

import java.util.Scanner;

public class Bill {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println(" enter the price of pencil in rs ");
        float pencil = sc.nextFloat();

        System.out.println(" enter the price of pen in rs ");
        float pen = sc.nextFloat();

        System.out.println(" enter the price of eraser in rs ");
        float eraser = sc.nextFloat();

        float sum = pencil + pen + eraser ;


        System.out.println(" Bill with GST : ");
        float gst = sum + sum*18/100 ;

        System.out.println(gst + " rs");

        int $ = 24;




    }
}
