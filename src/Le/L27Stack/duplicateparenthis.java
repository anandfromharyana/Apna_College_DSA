package Le.L27Stack;

import java.util.Stack;

public class duplicateparenthis {

    public static boolean checkdupliparan(String str ){

        Stack<Character> s = new Stack<>();

        for (int i = 0 ; i < str.length() ; i++){

            char ch = str.charAt(i);

            // closing
            if (ch == ')'){
                int count = 0 ;

                while (!s.empty() && s.peek()!= '('){
                    s.pop();
                    count ++;
                }

                if (count < 1 ){
                    return true ;
                }else {
                    s.pop();
                }
            }else {
                s.push(ch);
            }
        }


        return false ;
    }

    public static void main(String[] args) {
        String str = "((a+b))";
        String str2= "((a+b)+(c+d))";
        System.out.println(checkdupliparan(str));
        System.out.println(checkdupliparan(str2));

    }
}
