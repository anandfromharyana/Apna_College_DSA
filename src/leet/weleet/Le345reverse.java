package leet.weleet;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class Le345reverse {

    public static String reverseVowels(String s) {


        int l = 0 ;
        int r = s.length()-1;

        HashSet<Character> hashset = new HashSet<>();
        hashset.add('a');        hashset.add('A');
        hashset.add('e');        hashset.add('E');
        hashset.add('i');        hashset.add('I');
        hashset.add('o');        hashset.add('O');
        hashset.add('u');        hashset.add('U');

        char arr[] = s.toCharArray();

        while (l<r  &&   r >=0){

            if ( !hashset.contains(arr[l])){
                l++;
             //   System.out.println(l);
            }
            if ( !hashset.contains(arr[r])){
                r--;
          //      System.out.println(r);
            }
          //  System.out.println();
            if (hashset.contains(arr[l]) && hashset.contains(arr[r])){
                char c = arr[l] ;
                arr[l] = arr[r];
                arr[r] = c ;

                l++;
                r--;
            }
        }
        String ans =  new String();
        for (int i = 0 ; i < arr.length;i++){
            ans = ans+arr[i];
        }

        return ans ;
    }

    public static void main(String[] args) {

        String s = "IceCreAm" ;
        System.out.println(reverseVowels(s));
    }
}
