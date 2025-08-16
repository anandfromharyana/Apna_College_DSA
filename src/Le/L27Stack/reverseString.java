package Le.L27Stack;

import java.util.Stack;

public class reverseString {

    // reverse the string using the stack

    public static String reversestr(String str){
        Stack<Character> ch = new Stack<>() ;

        int indx = 0 ;
        while (indx < str.length() ){
            ch.push(str.charAt(indx));
            indx++;
        }

        StringBuilder result = new StringBuilder("");

        while (!ch.empty()){
            char curr = ch.pop();
            result.append(curr);

        }

        return result.toString();

    }


    public static void main(String[] args) {
        String str = "Anand Verma";
        System.out.println(reversestr(str));


    }
}
