package leet.weleet;

import Le.L36hashing.Treehashmapss;

import java.util.TreeMap;
import java.util.TreeSet;

public class Le16closest {


    public static int threeSumClosest(int[] nums, int target) {

        TreeSet<Integer> tr = new TreeSet<>();


        for (int i = 0 ; i < nums.length ; i++ ){

            for (int  j = i+1 ; j < nums.length  ; j++){

                for (int k = j+1 ; k < nums.length ; k++){

                    int temp = nums[i]+nums[j]+nums[k];
                     tr.add(temp);
                }

            }

        }

        System.out.println(tr);




        return 0 ;

    }

    public static void main(String[] args) {

        int nums[] = {1,1,1,0 }, target = 100 ;
        System.out.println(threeSumClosest(nums,target));
    }
}
