package leet.weleet;

import java.util.*;

public class Le1365 {

    public static int[] smallerNumbersThanCurrent(int[] nums) {

        int x[] = nums.clone() ;
        Arrays.sort(x);

        LinkedHashMap<Integer,Integer> hm = new LinkedHashMap<>();
        for (int i  = 0 ; i < x.length;i++){
             if (hm.containsKey(x[i])){
                continue;
            }
            hm.put(x[i],i);
        }


        int ans[] = new int[nums.length];
        for (int i = 0 ; i < x.length;i++){
            ans[i] = hm.get(nums[i]);

        }

        return ans  ;
    }

    public static void main(String[] args) {

        int x[] = {8,1,2,2,3};
        System.out.println(smallerNumbersThanCurrent(x));
    }
}
