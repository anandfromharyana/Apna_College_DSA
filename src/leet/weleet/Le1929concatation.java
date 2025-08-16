package leet.weleet;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Le1929concatation {
    public static int[] getConcatenation(int[] nums) {
        int l = nums.length;

        int []  newarr = new int[2*l];

        for (int i = 0 ; i < l ; i++){
            newarr[i] = nums[i] ;
        }

        for (int i = l  ; i < newarr.length ; i++){
            newarr[i] = nums[i-l];
        }

        return newarr;
    }
    public static void main(String[] args) {
            int []nums = {1, 2, 1};

        System.out.println( Arrays.toString(getConcatenation(nums)));

    }
}
