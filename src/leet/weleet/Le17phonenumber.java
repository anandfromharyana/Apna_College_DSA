package leet.weleet;

import kotlin.jvm.internal.MagicApiIntrinsics;

import java.util.*;

public class Le17phonenumber {

    public static List<String> letterCombinations(String digits) {
        ArrayList<Integer> num = new ArrayList<>();

        for (int i = 0 ; i < digits.length() ; i++){
            num.add(  (int) digits.charAt(i)-48);
        }
        System.out.println(num);
        ArrayList<String> ans = new ArrayList<>();
        



        return ans;
    }

    public static void main(String[] args) {
        String digits = "23";
        System.out.println(letterCombinations(digits));
    }
}
