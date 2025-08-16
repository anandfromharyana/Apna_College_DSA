package Le.wedone.Lect12;

import java.util.Scanner;

public class Bionomial {
    public static int Bio(int N){

        int mul = N ;

        while (N-1>1){
            int bio = mul*(N-1);
            mul = bio ;
            N--;

        }
        return mul;
    }

    public static  void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int r = sc.nextInt();

        int nf = Bio(n);
        int rf = Bio(r);
        int rr = n-r ;
        int nr =Bio(rr);

        int ans = nf / rf*nr ;
        System.out.println(ans);



    }
}
