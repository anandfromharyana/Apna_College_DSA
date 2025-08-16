package leet.weleet;

import java.util.ArrayList;
import java.util.List;

public class Le2824count {

    public static int countPairs(List<Integer> nums, int target) {

        int ans = 0 ;


        for (int i = 0 ; i < nums.size();i++){

            for (int j = i+1 ; j < nums.size();j++ ){

                if ( i < j  ){
                    if (nums.get(i) +nums.get(j) <target){
                        //System.out.println(i +" "+j);
                        ans++;
                    }
                }

            }
        }


        return ans ;
    }


    public static void main(String[] args) {
       int   target = 2 ;
       int arr[] = {-1,1,2,3,1};

       ArrayList<Integer> nums = new ArrayList<>();
       for (int i = 0 ; i <arr.length ;i++) nums.add(arr[i]);

        System.out.println(countPairs(nums,target));
    }
}
