package Le.wedone.L17Strings;

import java.util.Scanner;

public class Shortpath {
    public static void main(String[] args) {
        System.out.println("Make sure that your  capslock key is on \n " +
                "and Enter the DIrection in 'W' , 'E' , 'N' , 'S' only : " );
        Scanner sc = new Scanner(System.in);

        String direction = sc.next();
        double l = 0 ;
        double b = 0 ; // breadth

        int i = 0  ;

        for (  i = 0 ; i <direction.length() ; i++ ){
            if (direction.charAt(i) == 'W' ){
                l = l -1 ;
            } else if (direction.charAt(i) == 'E' ) {
                l = l + 1 ;

            } else if (direction.charAt(i) == 'N' ){
                b = b + 1 ;

            } else if (direction.charAt(i) == 'S' ){
                b = b - 1 ;
            }else {
                System.out.println("Invalid  Input ");
                break;
            }
        }

        double displacement = Math.sqrt(l*l+b*b);
        System.out.println(displacement);
        // WNEENESENNN  == 5.0
    }
}
