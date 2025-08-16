package As.Assi6;
// Flowcharttocalculatetheareaofacircle

import java.util.Scanner;

public class Q1area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double r = sc.nextInt();
        double area = Math.PI*r*r;
        System.out.println(area + "cm²");

    }
}

