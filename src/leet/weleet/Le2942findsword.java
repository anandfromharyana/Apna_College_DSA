package leet.weleet;

import java.util.ArrayList;
import java.util.List;

public class Le2942findsword {

    public static List<Integer> findWordsContaining(String[] words, char x) {
        List<Integer> ll = new ArrayList<>();
        for(int i = 0 ; i <words.length ; i++){

            String c =  String.valueOf(x) ;
            if(words[i].contains(c)){
                ll.add(i);
            }

        }

        return ll;

    }

    public static void main(String[] args) {
        String str[] = {"abc","bcd","aaaa","cbc"};
        System.out.println(findWordsContaining(str,'a'));
    }
}
