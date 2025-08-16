package Le.wedone.Lect6;

import java.util.Scanner;

public class SumN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
////         we know that sum of natural no = n * (n-1) / 2
//        System.out.println(n*(n+1)/2);


        int sum   = 0 ;
        int count = 1 ;


        while (count <= n ){
            sum = sum + count ;
            count++;
        }
        System.out.println(sum);
    }
}
