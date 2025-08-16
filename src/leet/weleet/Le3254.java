package leet.weleet;

import java.util.Arrays;

public class Le3254 {

    public static void main(String[] args) {
        Solution s = new Solution();
        int [] nums = {1,2,3,4,3,2,5} ;
        int k = 3;
        System.out.println(Arrays.toString(s.resultsArray(nums,k)));

    }
}

class Solution {
    public int[] resultsArray(int[] nums, int k) {
        int len = nums.length;
        int ans[] = new int[len-k+1];
//        var v = len ;//

        for (int i = 0 ; i < len -k+1 ; i++){

             int count  = 0 ;
            for (int j = i ; j < k+i ; j++){
                System.out.print(nums[j]);
                count++;
                if ( nums[j]  != nums[j+1]-1 ){
                     break;
                }

            }
            if (count<k){
                ans[i] = -1;
            }else {
                ans[i] = nums[i+k-1];
            }
            System.out.println();
        }

        return ans;
    }
}
// int ans[] = new int[nums.length-k+1];
//        int z = 0;
//
//        for(int i = 0 ; i < nums.length-k ;i++){
//
//            int max = nums[i] ;
//
//            for(int j = i+1 ; j < k+i ; j++ ){
//                if(nums[j+1] < nums[j]){
//                    ans[z] = -1;
//                    break;
//                }
//                max++;
//            }
//
//            if(ans[z]>0){
//                ans[z] = nums[i+k-1];// nums[i+k-1];
//            }
//
//
//            z++;
//
//        }