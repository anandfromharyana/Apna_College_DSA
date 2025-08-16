package leet.weleet;

import java.util.Arrays;

public class Le169majority {
    public static int majorityElement(int[] nums) {

        Arrays.sort(nums);
        int x  = nums[ nums.length/2] ;


         return x ;
    }
    public static void main(String[] args) {
       int nums[]  = {3, 2, 3};
        System.out.println(majorityElement(nums));
    }
}
