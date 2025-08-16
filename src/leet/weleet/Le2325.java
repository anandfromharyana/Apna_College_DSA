package leet.weleet;

import java.util.HashMap;

public class Le2325 {
    public static String decodeMessage(String key, String message) {

        String ans = "";
        HashMap<Character,Character> ck = new HashMap<>();

        char c = 'a';
        for (int i = 0 ; i < key.length();i++){
             if(key.charAt(i) == ' '){
                 continue;
             }
            if (!ck.containsKey(key.charAt(i))) {
              // System.out.println(c+" "+key.charAt(i));
                ck.put(key.charAt(i),c );
                c++;
            }

        }

        for (int i = 0 ; i <message.length();i++){
            if(message.charAt(i) == ' '){
                ans = ans+" ";
                continue;
            }
            ans = ans+ ck.get(message.charAt(i));
        }
        System.out.println(message.toCharArray() );


        return ans ;

    }
    public static void main(String[] args) {
        String key = "the quick brown fox jumps over the lazy dog" ;
        String message  = "vkbs bs t suepuv" ;
        System.out.println(decodeMessage(key,message));
    }
}
