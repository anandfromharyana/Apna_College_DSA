package leet.weleet;

import java.util.HashMap;

public class Le409longestpalaindormoe {
    public  static int longestPalindrome(String s) {

        int ans = 0 ;
        int len = s.length();
        if (len == 1 ){
            return 1 ;
        }
        HashMap<Character,Integer> hm = new HashMap<>();

        for (int i = 0 ; i < len ; i ++){
            char ch = s.charAt(i) ;
            hm.put(ch,hm.getOrDefault(ch,0)+1);
        }
       if (hm.values().size() == 1 ){

           return len;
       }

        boolean oddceck = false ;
        for (Integer k : hm.values()){

            if (!oddceck){
                if (k % 2 == 1 ){
                    oddceck = true ;
                }
            }

            if (k > 1 ){
                if (k % 2 == 0 ){
                    ans = ans + k ;
                }else {
                    ans = ans + k - 1 ;
                }
            }

        }
        if (oddceck){
            ans++;
        }


        return ans ;
    }

    public static void main(String[] args) {

        String s = "bananas" ;
        System.out.println(longestPalindrome(s));
    }
}
