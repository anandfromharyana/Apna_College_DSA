package leet.weleet;

import java.util.*;

public class Le49GroupAnangrams {
    public static List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> ans = new ArrayList<>() ;

//        for (int i = 0; i < strs.length; i++) {
//            ans.add(new ArrayList<>());
//            ans.add(strs[i]);
//        }


        return ans ;
    }
    public static void main(String[] args) {
        String strs[] = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(strs));
    }
}

////
//List<List<String>> ss = new ArrayList<>();
//List<String> str = new ArrayList<>();
//Map<String,String> hm = new TreeMap<>();
//
//
//        for (int i = 0 ; i< strs.length;i++){
//
//String temp = "";
//char x[] = strs[i].toCharArray();
//            Arrays.sort(x);
//            for (int j = 0 ; j < x.length; j++ ){
//temp = temp + x[j];
//        }
//        hm.put(strs[i],temp);
//            str.add(temp);
//ArrayList<String> tt = new ArrayList<>();
//            tt.add(temp);
//           ss.add(tt);
//
//        }
//
//                Arrays.sort();
//        System.out.println(str);
//
//
//
//
//        return ss ;
