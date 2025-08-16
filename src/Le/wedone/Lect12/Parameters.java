package Le.wedone.Lect12;

// parameter and  arguments

import java.util.Scanner;

public class Parameters {
    public static int  sum(int a , int b) {   //  a and b are formal  parameters
                                             //    used in the definition

           ;
       // System.out.println(sum);

        return a+b;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int x = sc.nextInt();
        int y = sc.nextInt();
        int ans = sum(x,y); // arguments or actual parameters     or defined in the during the calling of function

        System.out.println(ans);
      }

}
