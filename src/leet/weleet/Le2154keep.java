package leet.weleet;

import java.util.HashSet;

public class Le2154keep {


    public static int findFinalValue(int[] nums, int original) {

        HashSet<Integer> hs = new HashSet<>();
        for (int i = 0; i < nums.length ; i++) {
            hs.add(nums[i]);
        }

       while (hs.contains(original)){
           original = original*2;
       }

        return  original ;
    }

    public static void main(String[] args) {

    }
}
