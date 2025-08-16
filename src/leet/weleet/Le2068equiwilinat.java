package leet.weleet;

import java.util.HashMap;

public class Le2068equiwilinat {

    public static boolean checkAlmostEquivalent(String word1, String word2) {

        HashMap<Character , Integer> w1 = new HashMap<>();
        HashMap<Character , Integer> w2 = new HashMap<>();

        for (int i = 0; i < word1.length() ; i++) {
            w1.put(word1.charAt(i),w1.getOrDefault(word1.charAt(i),0)+1);
        }

        for (int i = 0; i < word2.length(); i++) {
            w2.put(word2.charAt(i),w2.getOrDefault(word2.charAt(i),0)+1);
        }
        for (char ans = 'a'; ans <= 'z'  ; ans++) {
            int x = 0 ;
            int y = 0 ;
            if (w1.containsKey(ans)){
                  x = w1.get(ans);
            }if (w2.containsKey(ans)){
                  y = w2.get(ans);
            }
            int temp = x - y ;
            if (temp < 0 ) temp = - temp;
            if (temp>3) return false ;

        }

        return true ;
    }
    public static void main(String[] args) {
        String word1 = "aaaa", word2 = "bccb";
        System.out.println(checkAlmostEquivalent(word1,word2));
    }
}
