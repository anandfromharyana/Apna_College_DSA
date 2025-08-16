package As.Assi11;

import java.util.Scanner;

public class Binary0and1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter thr number of lines in which the code is written");

        int x  = sc.nextInt();

        for (int i = 1 ; i <= x ; i++) {


                   if(i%2!=0){
                        for (int m = 1 ; m <= i ; m++) {
                            if (m % 2 != 0) {
                                System.out.print("1");
                            } else {
                            System.out.print("0");
                        }
                    }
                   }else {
                     for (int k = 1 ; k <= i ; k++) {
                           if (k % 2 != 0) {
                            System.out.print("0");
                           }  else {
                        System.out.print("1");
                    }
                }

            }
            System.out.println();
        }

    }
}

