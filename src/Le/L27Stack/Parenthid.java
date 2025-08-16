package Le.L27Stack;

import java.util.Stack;

public class Parenthid { // parenthsis

    public static boolean isparenthis(String str  ){

        Stack<Character> s  = new Stack<>();

        for (int i = 0 ; i < str .length() ; i++ ){
            char ch = str.charAt(i);

            if (ch == '(' || ch =='{' || ch == '[' ){
                s.push(ch);
            }else {
                if (s.empty()){
                    return false ;
                }

                if (s.peek() == '(' && ch == ')' || s.peek() == '{' && ch == '}' || s.peek() == '[' && ch == ']'){
                    s.pop();
                }else {
                    return false ;
                }
            }

        }

        if (s.empty()){
            return true ;
        }else {
            return false ;
        }


    }


    public static void main(String[] args) {
        String ch = "({[]}()";
        System.out.println(isparenthis(ch));
         ;
    }
}
