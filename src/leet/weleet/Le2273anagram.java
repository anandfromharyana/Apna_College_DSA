package leet.weleet;

import java.util.*;


public class Le2273anagram {

    public static boolean anagram(String x , String y ){
        boolean ans = true ;

        for (int i = 0 ; i < x.length() ; i++){

            if (x.length() == y.length()){

                 x = x.toLowerCase() ;
                 y = y.toLowerCase() ;

                 char [] chx = x.toCharArray();
                 char [] chy = y.toCharArray();

                Arrays.sort(chx);
                Arrays.sort(chy);

                if (Arrays.equals(chx,chy)){
                    return ans ;
                }


            }

        }



        return false ;
    }

    public static void main(String[] args) {
        String [] words = {"abba","baba","bbaa","cd","cd"};


        for (int i = 1 ; i < words.length ; i++) {

            if (anagram(words[i], words[i-1]) == true ){

                words[i] = "";
            }
        }

        for (int i = 0 ; i < words.length ; i++){
            System.out.print(words[i]+" ");
        }
    }
}
