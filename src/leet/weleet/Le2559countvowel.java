package leet.weleet;

import java.util.*;

public class Le2559countvowel {

    public static int[] vowelStrings(String[] words, int[][] queries) {
        int len = queries.length;
        int ans[] = new int[len];
        HashSet<Character> hs = new HashSet<>();
        hs.add('a');
        hs.add('e');
        hs.add('i');
        hs.add('o');
        hs.add('u');

        HashMap<Integer,Boolean> hmtf = new HashMap<>();
        HashMap<Integer,Integer> prefixsums = new HashMap<>();
        HashMap<Integer,Integer> falsevalues = new HashMap<>();

        int s = 0 ;

        int prevoisornext = 0 ;
        for (int i = 0 ; i <words.length ; i++){
            String t = words[i];
            int tl = t.length();

            if (hs.contains(t.charAt(0)) && hs.contains(t.charAt(tl-1))){
                prefixsums.put(i,s);
                s++;
                hmtf.put(i,true);
                prevoisornext = i ;
            }else {
                hmtf.put(i,false);
                falsevalues.put(i,prevoisornext);
            }
        }

        System.out.println(hmtf);
        System.out.println(prefixsums);
        System.out.println(falsevalues);

        for (int i = 0 ; i < len ; i ++){
            int a = queries[i][0];
            int b = queries[i][1];

            if (hmtf.containsKey(a) && hmtf.containsKey(b)){
                a = prefixsums.get(a);
                b = prefixsums.get(b);
                ans[i] = b - a  ;

            }

            if (  !hmtf.containsKey(a)  && hmtf.containsKey(b)){

                int aa = falsevalues.get(a);
                a = prefixsums.get(aa);
                b = prefixsums.get(b);
                ans[i] = b - a ;

            }
            if (  hmtf.containsKey(a)  && !hmtf.containsKey(b)){

                int bb = falsevalues.get(b);
                a = prefixsums.get(a);
                b = prefixsums.get(bb);
                ans[i] = b - a +1;

            }

            if (  !hmtf.containsKey(a)  && !hmtf.containsKey(b)){

                int bb = falsevalues.get(b);
                a = prefixsums.get(a);
                b = prefixsums.get(bb);
                ans[i] = b - a ;

            }






        }


        return ans;
    }

    public static void main(String[] args) {

      String words[] = {"b","rmivyakd","kddwnexxssssnvrske","vceguisunlxtldqenxiyfupvnsxdubcnaucpoi","nzwdiataxfkbikbtsjvcbjxtr","wlelgybcaakrxiutsmwnkuyanvcjczenuyaiy","eueryyiayq","bghegfwmwdoayakuzavnaucpur","ukorsxjfkdojcxgjxgmxbghno","pmgbiuzcwbsakwkyspeikpzhnyiqtqtfyephqhl","gsjdpelkbsruooeffnvjwtsidzw","ugeqzndjtogxjkmhkkczdpqzwcu","ppngtecadjsirj","rvfeoxunxaqezkrlr","adkxoxycpinlmcvmq","gfjhpxlzmokcmvhjcrbrpfakspscmju","rgmzhaj","ychktzwdhfuruhpvdjwfsqjhztshcxdey","yifrzmmyzvfk","mircixfzzobcficujgbj","d","pxcmwnqknyfkmafzbyajjildngccadudfziknos","dxmlikjoivggmyasaktllgmfhqpyznc","yqdbiiqexkemebyuitve"} ;
       int queries[][] = {{5, 21} }
               ;

        System.out.println();
        System.out.println(Arrays.toString(vowelStrings(words,queries)));


    }
}


//            if (hmtf.get(a) ){
//                a = presum.get(a);
//            }else {
//                a = temp.get(a);
//            }
//
//            if (hmtf.get(b)){
//                b = presum.get(b);
//                ans[i] = b-a+1 ;
//            }else {
//                b = temp.get(b);
//                ans[i] = b - a - 1 ;
//                if (ans[i] <= -1  ) ans[i] =  0;
//            }

































//

//public static int count(String[] str , int a , int b ){
//
//    HashSet<Character> hs = new HashSet<>();
//    hs.add('a');
//    hs.add('e');
//    hs.add('i');
//    hs.add('o');
//    hs.add('u');
//    int n = 0 ;
//    for ( int i = a  ; i <= b ; i ++ ){
//        if (  hs.contains(str[i].charAt(0)) && hs.contains(str[i].charAt(str[i].length()-1))){
//            n++;
//        }
//    }
//
//
//    return n ;
//}
//
//public static int[] vowelStrings(String[] words, int[][] queries) {
//
//
//    int len = queries.length;
//    int ans[] = new int[len];
//
//
//
//    for (int i = 0 ; i < len ; i++){
//        int x = queries[i][0];
//        int y = queries[i][1];
//
//        int c = count(words,x,y);
//        // if ( c >0 ){
//        ans[i] = c ;
//        // }
//
//
//    }
//
//
//    return ans;
//}






//
//
//
//int sum = 1 ;
//
//        for (int i = 0 ; i <words.length ; i++){
//String t = words[i];
//int tl = t.length();
//
//              if (hs.contains(t.charAt(0)) && hs.contains(t.charAt(tl-1))){
//        hm.put(i,sum);
//sum++;
//        }
//        }
//
//        for (int i = 0 ; i < len ; i ++){
//int a = queries[i][0];
//int b = queries[i][1];
//
//
//
//            if (hm.containsKey(i)){
//ans[i]  = hm.get(b)-hm.get(a);
//            }
//                    }
//
