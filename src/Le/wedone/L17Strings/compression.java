package Le.wedone.L17Strings;

import java.util.Scanner;

public class compression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        StringBuilder sb = new StringBuilder("");
        sb.toString();

        sb.append(str.charAt(0));

        int count = 1 ;

        for (int i = 1 ; i <str.length() ; i++){

            char ch = str.charAt(i-1);

            if (str.charAt(i) == ch) {
                count = count + 1 ;

                if (i == str.length()-1){
                    sb.append(count);
                }
                continue;
            }else {
                if (count > 1 ){
                    sb.append(count);
                    count = 1 ;
                }

                sb.append(str.charAt(i));
            }

        }


        System.out.println(sb);

    }
}
   // int count = 1 ;
//        int i = 1 ;
//        while (i < str.length() ){
//
//            int l = i-1 ;
//            char ch = str.charAt(l);
//
//
//            if (str.charAt(i) == ch) {
//                count++ ;
//
//                continue;
//            }
//
//            if (str.charAt(i) != ch) {
//                sb.append(count);
//                sb.append(str.charAt(i));
//            }
//            i++;
//
//
//        }
