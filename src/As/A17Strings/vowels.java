package As.A17Strings;

import java.util.Scanner;

public class vowels {

    public static void maireplace() {
        String str = "ApnaCollege".replace("l", "");
        System.out.println(str);
    }



    public static void str() {
        String str = "ShradhaDidi";
        String str1 = "ApnaCollege";
        String str2 = "ShradhaDidi";
        System.out.println(str.equals(str1) + " " + str.equals(str2));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        int count = 0 ;




        for (int i = 0 ; i <str.length(); i++){

            if (str.charAt(i) == 'a' || str.charAt(i) =='e' || str.charAt(i) =='i' || str.charAt(i) =='o' ||str.charAt(i) =='u'){
                count ++ ;
            }
        }

        System.out.println("The No. of vowels count is : " + count );
        str();
        maireplace();
    }
}
