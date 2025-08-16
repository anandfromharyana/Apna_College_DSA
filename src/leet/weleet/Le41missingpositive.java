package leet.weleet;

import java.util.Arrays;

public class Le41missingpositive {

    public static int firstMissingPositive(int[] ans) {
        Arrays.sort(ans);
        int[] nums = Arrays.stream(ans).distinct().toArray();


        int len = nums.length ;
        if ( len == 1 && nums[0] != 1 ){
            return 1 ;
        }

        int count = 0;

        for(int i = 0 ; i < len ; i++){

            if(nums[i] > 0 ){
                count++;
            }

            if (count > 0 ){
                if (nums[i ] != count){
                    return count ;
                }
            }


        }

        return count+1 ;

    }

        public static void main(String[] args) {

//        int arry[] = {-1,0,1,2,4,5,6,7,8,9};
        int arry[] = {0,2,2,1,1,1,1};
            System.out.println(firstMissingPositive(arry));
    }
}
