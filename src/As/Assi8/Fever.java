package As.Assi8;

import java.util.Scanner;

public class Fever {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double temp = 103.5;

        if (temp>100){
            System.out.println("fever");
        }else {
            System.out.println("you dont have fever");
        }
    }
}
