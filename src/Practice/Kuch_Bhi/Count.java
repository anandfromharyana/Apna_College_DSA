package Practice.Kuch_Bhi;

import java.util.Scanner;

public class Count {

    public static int sum(int a, int b){
        int c = a + b;
        return c;
    }


    public static void print(int a){
        if(a == 0){
            return;
        }

        System.out.println(a);

        print(a - 1);
    }



    public static int fact(int a){
        if(a == 1){
            return 1;
        }

        return fact(a-1)*a;
    }
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

//        int a = s.nextInt();
//        int b = s.nextInt();
//
//        System.out.println(sum(a,b));


//        here is the code for factorial

//        int z = s.nextInt();
//
//        print(z);

        int x = s.nextInt();

        System.out.println(fact(x));


    }
}
