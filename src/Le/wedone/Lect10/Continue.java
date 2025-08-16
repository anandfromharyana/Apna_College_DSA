package Le.wedone.Lect10;

import java.util.Scanner;

public class Continue {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        for (int i =0 ; i<i+1 ;i++){
            System.out.print("Enter Your Number :");

            i = sc.nextInt();


            if (i%10==0){
                System.out.println("Skipped");
                continue;
            }
            System.out.println("Your Number is :"+i);
        }
    }
}
