package leet.weleet;

import java.util.Stack;

public class Le2000prefix{

    public static String reversePrefix(String word, char ch) {
        Stack<Character> e = new Stack<Character>();
        int i = 0 ;

        while (word.charAt(i) != ch    ){
            e.push(word.charAt(i));

            if(i ==word.length()){
                break;
            }
            i++;
        }



         int j = 0 ;
         StringBuilder s = new StringBuilder();
         s.append(ch);
         while (!e.isEmpty() && i+1 !=j){
            char c = e.pop();
            System.out.println(c);
             s.append(c);

            j++;
         }

         for (int x = i+1 ; x <word.length();x++){
             s.append(word.charAt(x));
         }
       return s.toString();
    }
    public static void main(String[] args) {
        String word = "abcdefd";
        char ch = 'd';

        System.out.println(reversePrefix(word,ch));

    }
}
//StringBuilder s = new StringBuilder();
//
//        int pointer = 0 ;
//
//        for (int i = 0 ; i <word.length() ; i++ ){
//            if (word.charAt(i) == ch){
//                pointer = i ;
//                break;
//            }
//        }
//
//        for (int i = pointer ; i >= 0; i--){
//            s.append(word.charAt(i));
//        }
//
//        for (int i = pointer+1 ; i < word.length()   ; i++ ){
//            s.append(word.charAt(i));
//        }
//
//
//        return s.toString();
