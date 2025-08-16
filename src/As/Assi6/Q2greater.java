package As.Assi6;
//  Flowcharttofindthegreatestfrom2numbers.

import java.util.Scanner;

public class Q2greater {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        if(a > b ){
            System.out.println(a);
        }else {
            System.out.println(b);
        }
    }
}
