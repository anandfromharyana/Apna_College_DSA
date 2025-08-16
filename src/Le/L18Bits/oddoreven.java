package Le.L18Bits;

import java.util.Scanner;

public class oddoreven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt() ;
        int bitmsak = 1 ;

         if(( num & bitmsak) == 0){
            System.out.println("even");
        }else {
            System.out.println("odd");
        }

        
    }
}
