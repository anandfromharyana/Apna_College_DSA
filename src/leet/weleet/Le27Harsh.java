package leet.weleet;

import java.util.Arrays;

public class Le27Harsh {
    public static void main(String[] args) {
        int[] nums={0,1,2,2,3,0,4,2};
        int val=2;
        int pt=nums.length-1;
        for(int i=0; i<nums.length; i++){
            if(nums[pt]==val){
                pt--;
            }
            if(nums[i]==val){
                int temp=nums[i];
                nums[i]=nums[pt];
                nums[pt]=temp;
            }
            if(i==pt){
                break;
            }
        }
        System.out.println(Arrays.toString(nums));
    }
}
