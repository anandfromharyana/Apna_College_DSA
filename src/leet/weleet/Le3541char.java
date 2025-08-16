package leet.weleet;

import java.util.HashMap;

public class Le3541char {
    public int maxFreqSum(String s) {

        HashMap<Character,Integer> hs = new HashMap<>();

        for (int i = 0 ; i <s.length() ; i++){
            hs.put(s.charAt(i),hs.getOrDefault(s.charAt(i),0)+1);
        }
        System.out.println(hs);

        int v = 0 ;
        int c = 0 ;

        String temp = "aeiou";

        for (Character k : hs.keySet()){
            if(temp.contains(k+"")){
                v = Math.max(v,hs.get(k));
            }else {
                c = Math.max(c,hs.get(k));
            }
        }


        return v+c ;

    }
}
