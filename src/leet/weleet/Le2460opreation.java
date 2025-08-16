package leet.weleet;

import java.util.Arrays;

public class Le2460opreation {
    public static int[] applyOperations(int[] nums) {

        for (int i = 0 ; i < nums.length -1 ;i++){
            if (nums[i] == nums[i+1]){
                nums[i] = nums[i]*2;
                nums[i+1] = 0 ;
            }
        }

        int ans[] = new int[nums.length];
        int k = 0 ;
        for (int i = 0 ; i < nums.length ; i++){
            if (nums[i] != 0){
                ans[k] = nums[i];
                k++;
            }
        }

        System.gc();
        return ans ;
    }

    public static void main(String[] args) {
        int nums[] = {1,2,2,1,1,0};
        System.out.println(Arrays.toString(applyOperations(nums)));
    }
}
