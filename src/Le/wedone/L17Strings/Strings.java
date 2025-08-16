package Le.wedone.L17Strings;

import java.util.Scanner;

public class Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Strings in java are immutable ;

//        String str = "Hi Gujju";
//
//        str = "Hey Annu";   // wtf it has changed !
//        System.out.println(str);
//
//        System.out.println("Enter full line : ");
//        String and ;
//        and = sc.nextLine();
//        System.out.println(and);
//
//        String an = new String();
//        System.out.println("Enter one word only : ");
//        an = sc.next();
//        System.out.println(an);
//        System.out.println(an.length());


        // length

        String s1 = "Anand";
        String s2 = new String();
        s2 = "Anand";
        String s3 = "Anand";

        if (s1==s2){
            System.out.println("sahi");
        }else {
            System.out.println("galt");
        }
    }
}
