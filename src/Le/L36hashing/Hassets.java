package Le.L36hashing;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Hassets   {

    public static int findDuplicate(int[] nums) {

        int ans = 0 ;

        int n = nums.length ;

        HashSet < Integer> sett = new HashSet<>();
        int coint = 0 ;
        for (int i = 0 ; i < n ; i ++ ){

            sett.add(nums[i]);
            coint++;
            if (sett.size() != coint){
                return nums[coint];
            }

        }

        return ans ;
    }
    public static void main(String[] args) {
        HashSet<Integer> hs = new HashSet<>();
        hs.add(7);
        hs.add(7);
        hs.add(5);


        System.out.println(hs.isEmpty() );

        System.out.println(hs);
        System.out.println(hs.contains(8));
    }
}
