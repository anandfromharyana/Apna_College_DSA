package leet.weleet;

import java.util.Arrays;

public class Le2161pivoit {


    public static int[] pivotArray(int[] nums, int pivot) {

        int arrr[] = new int[nums.length];

        int k = 0 ;
        for (int i = 0 ; i < nums.length;i++){
            if (nums[i]<pivot){
                arrr[k]  = nums[i];
                k++;
            }
        }

        for (int i = 0 ; i < nums.length;i++){
            if (nums[i]==pivot){
                arrr[k]  = nums[i];
                k++;
            }
        }
        for (int i = 0 ; i < nums.length;i++){
            if (nums[i]>pivot){
                arrr[k]  = nums[i];
                k++;
            }
        }
        return arrr;
    }


    public static void main(String[] args) {

        int nums[] = {9,12,5,10,14,3,10}, pivot = 10;
        System.out.println(Arrays.toString(pivotArray(nums,pivot)));
    }
}
