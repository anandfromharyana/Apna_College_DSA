package leet.weleet;

import java.util.Arrays;
import java.util.HashSet;

public class Le3105subarray {

    public static int longestMonotonicSubarray(int[] nums) {

        HashSet<int[]> hs = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {
            for (int j = i+1; j <= nums.length ; j++) {
                int b1[] = Arrays. copyOfRange(nums, i, j);
                hs.add(b1);

            }
        }


        int max = 1;

        for (int[] k : hs ){

            int km = 0 ;
            int kl = 0;

            for (int i = 1 ; i < k.length  ; i++){

                if (! (  k[i]  >= k[i-1])){
                      km ++ ;
                      if (i == k.length-1){
                          km++;
                      }
                }if (! (  k[i]  <= k[i-1])){
                      kl++ ;
                      if (i == k.length-1){
                          kl++;
                      }
                }
            }
         System.out.print(   km+"     "+kl+"      ");

         System.out.println(Arrays.toString(k));

            if (km == k.length){
                max = Math.max(max, km) ;
            }else  max = Math.max(max, kl) ;



        }



        return  max ;
    }

    public static void main(String[] args) {

        int arr[] = {1,4,3,3,2};

        System.out.println(  longestMonotonicSubarray(arr)   );
    }
}
