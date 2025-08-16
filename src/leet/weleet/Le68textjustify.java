package leet.weleet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Le68textjustify {

    public static String addspace(String str , int maxlen ){
        int len = str.length()-1;
        int zerocount = 0;
        int reallen = 0 ;


        for (int i = 0 ; i < len ; i++){
            if (str.charAt(i)=='0') {
                zerocount++;
            }else {
                reallen++;
            }
        }



        int tl = zerocount+reallen;

        System.out.println(tl);
        int zrr[] = new int[zerocount];

        int diff = maxlen-tl;
        System.out.println(diff);

        for (int i = 0 ; i < zrr.length;i++) {

            if (diff % zerocount == 0 ){
                diff = diff/zerocount + 1 ;
                zrr[i] = diff;
            }

        }
        System.out.println(Arrays.toString(zrr));

//        System.out.println(zerocount);
//        System.out.println(reallen);

        String ans = "";
        for (int i = 0 ; i < len;i++){
            if ( str.charAt(i) != '0'){
                ans = ans+str.charAt(i);
            }else {
                ans = ans+ " ";

            }
        }


        return  ans ;
    }

    public static List<String> fullJustify(String[] words, int maxWidth) {

        List<String> s = new ArrayList<>();

        int total = 0;
        String temp = "";

        for (int i = 0; i < words.length; i++) {

            total = total  + words[i].length();

            if (total <= maxWidth) {

                temp = temp + words[i]+"0";
                total++;
               // System.out.println(total);
                // special case
                if (i == words.length - 1) {
                    s.add("**"+temp+"**");
                }
            } else {
                s.add(addspace(temp,maxWidth));
                // s.add("**"+temp+"**");
                temp = "";
                total = 0;
                i--;
            }

        }

        return s;
    }

    public static void main(String[] args) {

        String words[] = {"Science","is","what","we","understand","well","enough","to","explain","to","a","computer.","Art","is","everything","else","we","do"};
        int maxWidth = 20;
        System.out.println(fullJustify(words, maxWidth));
    }
}


// LinkedHashMap<Integer, String> hm = new LinkedHashMap<>();
//        for (int i = 0; words.length > i; i++) {
//            hm.put(i, words[i]);
//        }
//        System.out.println(hm);