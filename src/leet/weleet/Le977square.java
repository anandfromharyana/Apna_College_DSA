package leet.weleet;

import java.util.Objects;
import java.util.Stack;
import java.util.Vector;

public class Le977square {
    public static int[] sortedSquares(int[] nums) {

        for(int i = 0 ; i < nums.length ;i++){
            int x = nums[i] * nums[i];
            nums[i] = x ;
        }

        Stack<Integer> x = new Stack<Integer>();
        for(int i = 0 ; i < nums.length;i++ ){
            x.push(nums[i]);
        }
        Integer[] array = x.toArray(new Integer[x.size()]);



        return nums;

    }

     public static void main(String[] args) {
         int[] nums = {-4, -1, 0, 3, 10};
         int ans[] = sortedSquares(nums);

         for (int x : ans){
             System.out.print(x+" ");
         }



     }
}
