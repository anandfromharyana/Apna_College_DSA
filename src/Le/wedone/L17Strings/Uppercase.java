package Le.wedone.L17Strings;

import java.util.Scanner;

public class Uppercase {
    public static void main(String[] args) {
        Scanner aaa = new Scanner(System.in);

        StringBuilder sb = new StringBuilder("");
        sb.toString();
        String str = aaa.nextLine();
     //   System.out.println(str.length());
        sb.append(Character.toUpperCase(str.charAt(0)));

        for (int i = 1 ; i <str.length()-1 ; i++){

            char ch = str.charAt(i);

            if (str.charAt(i-1) == ' '){
                sb.append(Character.toUpperCase(ch));
            }else {
                sb.append(ch);
            }
        }
        System.out.println(sb);
    }

//        System.out.println(str);
    }


//            char ch = str.charAt(i+1) ;
//
//            if (str.charAt(i) == ' ' || i == 0 ){
//                char temp = str.charAt(i+1);
//                char ch2  = Character.toUpperCase(temp);
//                 = ch2 ;
