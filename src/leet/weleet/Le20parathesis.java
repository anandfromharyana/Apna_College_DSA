package leet.weleet;

import java.util.ArrayList;

public class Le20parathesis {

    public static void main(String[] args) {
        String s = "()";
        System.out.println(isValid(s));
    }

    public static boolean isValid(String s) {
        int l = s.length();
        StringBuilder ts = new StringBuilder(s);

        ArrayList<Character> arr = new ArrayList<>();


        for (int i = 0 ; i <l;i++ ){
            arr.add(i,ts.charAt(i));
        }
        System.out.println(arr);

        for (int i = 0 ; i <l/2;i++){
            if (arr.toString().contains("()")){
                arr.remove('(');
            }
        }

        return false ;
    }
}
