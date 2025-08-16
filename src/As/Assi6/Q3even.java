package As.Assi6;

import java.util.Scanner;

// FlowcharttoprinttheEvennumbersbetween9and100.
public class Q3even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = 1 ;
        int a = 9 ;
        int b = 100 ;

        while (a<=b){
            int x = a % 2 ;
            if (x==0){
                System.out.println(a);
            }a++;
        }

    }
}
