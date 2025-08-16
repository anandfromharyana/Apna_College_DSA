package leet.weleet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Le290wordpattern {
    public static boolean wordPattern(String pattern, String s) {

        ArrayList<String> ts = new ArrayList<>();

        StringBuilder temp = new StringBuilder();
        for (int i = 0 ; i < s.length();i++ ){

           if (s.charAt(i) == ' '){
               ts.add(temp.toString());
               temp = new StringBuilder();
               continue;
           }
           temp.append(s.charAt(i));
        }ts.add(temp.toString());
      //  System.out.println(ts);

        HashSet<String> check = new HashSet<>(ts);

      //  System.out.println(check);
        HashMap<Character,String>  hm = new HashMap<>();

        for (int i = 0 ; i <pattern.length();i++){
            if( !hm.containsKey(s.charAt(i))){
                hm.put(pattern.charAt(i),ts.get(i));
            }
        }

        if (hm.size() > check.size()) return false;
//        System.out.println(hm.keySet());
//        System.out.println(hm.values());

        for (int i = 0 ; i < pattern.length();i++){
              if (!hm.get(pattern.charAt(i)).equals(ts.get(i))){
                  return false;
              }
        }


        return true ;
    }
    public static void main(String[] args) {
        String pattern = "abba", s = "dog dog dog dog" ;
        System.out.println(wordPattern(pattern,s));
    }
}




























//ArrayList<String> trs = new ArrayList<>();
//
//String temp = "";
//        for (int i = 0 ;i < s.length() ; i++){
//char c = s.charAt(i);
//            if (i  == s.length()-1) {
//temp = temp + c ;
//                    trs.add(temp);
//            }
//                    if (   c == ' '  ){
//        trs.add(temp);
//temp = "";
//        continue;
//        }temp = temp + c;
//        }
//HashMap<Character,String> hm = new HashMap<>();
//HashSet<String> set = new HashSet<>();
//
//        for (int i = 0 ; i < pattern.length() ; i++){
//String tt = trs.get(i);
//char c = pattern.charAt(i);
//            if (!hm.containsKey(c)){
//        hm.put(c,tt);
//            }
//                    set.add(tt);
//        }
//                if (hm.size()!= set.size() || trs.size()> set.size()){
//
//        return false ;
//        }
//
//        for (int i = 0 ; i < pattern.length() ; i++){
//        if (!hm.get(pattern.charAt(i)).equals(trs.get(i))){
//        return false  ;
//        }
//        }
//        return true ;