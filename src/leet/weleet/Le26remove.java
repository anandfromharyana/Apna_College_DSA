package leet.weleet;

import java.util.ArrayList;
import java.util.Arrays;

public class Le26remove {

    public static int removeDuplicates(int[] nums) {
        int n= nums.length;
        int index=1;
        for(int i=1;i<n;i++){


            if(nums[i] != nums[i-1]){
                nums[index++] = nums[i];
            }

            for (int ii = 0 ; ii < nums.length ; ii++){
                System.out.print(nums[ii] +" ");
            }
            System.out.println();

        }
        return index;
    }


    public static void main(String[] args) {
        int nums[] = {0,0,1,1,1,2,2,3,3,4};

        for (int i = 0 ; i < nums.length ; i++){
            System.out.print(nums[i] +" ");
        }
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

        int x = removeDuplicates(nums) ;

        System.out.println("ans" + x);



    }
}


//int x = 0 ;
//
//        int len = nums.length ;
//
//        for (int i = 0 ; i < len   ; i++ ){
//            int temp = nums[i];
//            for (int j = i+1 ;   j < len   ; j++){
//                if (temp == nums[j]){
//                    nums[j] = 101 ;
//                    i++;
//                }
//            }
//            x++;
//
//        }
//
//        Arrays.sort(nums);
//
//        return  x ;