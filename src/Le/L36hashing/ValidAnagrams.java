package Le.L36hashing;

import java.util.HashMap;

public class ValidAnagrams {
    public static boolean isAnagram(String s, String t) {
        HashMap<Character,Integer> hsm = new HashMap<>();
        HashMap<Character,Integer> htm = new HashMap<>();

        for (int i = 0 ; i <s.length();i++ ){
            hsm.put(s.charAt(i),hsm.getOrDefault(s.charAt(i),0 )+1);
            htm.put(t.charAt(i),htm.getOrDefault(t.charAt(i),0 )+1);
        }
        if (htm.equals(hsm)){
            return true;
        }

        return false ;
    }

    public static void main(String[] args) {
        String s = "anagram", t = "nagaram" ;
        System.out.println(isAnagram(s,t));
    }
}
// char arr[] = s.toCharArray();
// Arrays.sort(arr);
// char arr1[] = t.toCharArray();
// Arrays.sort(arr1);
// String s1 = String.valueOf(arr);
// String s2 = String.valueOf(arr1);
// if(s1.equals(s2)) {
//     return true;
// }
// else{
//     return false;
// }
