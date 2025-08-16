package leet.weleet;

import java.util.TreeMap;

public class Le1370increase {
    public static String sortString(String s) {

        StringBuilder ans = new StringBuilder();
        TreeMap<Character,Integer> hm = new TreeMap<>();

        for (int i = 0; i < s.length(); i++) {
            hm.put(s.charAt(i), hm.getOrDefault(s.charAt(i),0)+1);
        }

        char crr[] = new char[hm.size()];
        int  arr[] = new int[hm.size()];

       int i = 0 ;
       for (Character k : hm.keySet()){
           crr[i] = k;
           arr[i] = hm.get(k);
           i++;
       }
//        System.out.println(Arrays.toString(crr));
//        System.out.println(Arrays.toString(arr));

        while (ans.length() != s.length()){
            for (int j = 0; j < crr.length; j++) {
                if (arr[j] > 0 ){
                    ans.append(crr[j]);
                    arr[j] -= 1;
                }
            }
            for (int j = crr.length -1 ; j >= 0; j--) {
                if (arr[j] > 0 ){
                    ans.append(crr[j]);
                    arr[j] -= 1;
                }
            }
        }


//        System.out.println(ans);


        return ans.toString() ;
    }

    public static void main(String[] args) {
        System.out.println(sortString("anand"));
    }
}
