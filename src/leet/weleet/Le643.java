package leet.weleet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Le643 {

    public static double findMaxAverage(int[] nums, int k) {
        double sum =0;

        for (int i = 0 ; i <k ; i++){
            sum = sum+nums[i];
        }
        
        double  ksum = sum ;
        for (int i = k ;  i<nums.length; i++){
            ksum = ksum + nums[i] - nums[i-k];
            sum = Math.max(ksum,sum);
        }
        sum = sum/k;

//        for (int i = 0 ; i <=  nums.length-k  ;i++){
//
//            double tsum = 0 ;
//            int j = i ;
//            int tar = i+k;
//            while (j< tar ){
//                System.out.print(nums[j]);
//                tsum = tsum+nums[j];
//                j++;
//            }
//            System.out.println(" --> " +tsum);
//            sum = Math.max(tsum,sum);
//        }
//        sum = sum/k;

     return sum ;
    }

    public static void main(String[] args) {

        int [] i = {1,0,1,4,2} ;
        System.out.println(findMaxAverage(i,4));
        
    }

}
//public List<List<Integer>> permute(int[] nums) {
//    List<List<Integer>> ll = new ArrayList<>();
//
//    ll.add(1,);
//
//}
//
// for (int i = 0 ; i <nums.length ;i++){
//
//         for (int j = 0 ; j < nums.length ; j++){
//
//             int a = Math.abs(nums[i]);
//             int b = Math.abs(nums[j]);
//
//             if (a>b) {
//                 int temp = nums[i];
//                 nums[i] = nums[j];
//                 nums[j] = temp ;
//             }
//         }
//     }
//
//     for (int i = 0 ; i < k; i++){
//         sum = sum + (double) nums[i];
//     }
//
//     sum = (sum  / k );
//     System.out.println(Arrays.toString(nums));