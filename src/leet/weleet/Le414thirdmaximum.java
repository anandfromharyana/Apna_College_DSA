package leet.weleet;

import java.util.TreeSet;

public class Le414thirdmaximum {

    public static int thirdMax(int[] nums) {
        TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < nums.length; i++) {
            set.add(nums[i]);
        }
        int l = set.size();
        int temp[] = new int[l];

        int i = 0 ;
        for(Integer k : set){
            temp[i] = k ;
            i++;
        }
        System.out.println(set);


        if(l > 2 ){
            System.out.println("a");
            return temp[l-3];
        }else{
//        if (l > 1 ){
//            System.out.println("b");
//            return temp[l-2];
//        }else{
//            System.out.println("c");
            return temp[l-1];
        }

    }
    public static void main(String[] args) {

        int nums[] = {1,2 };
        System.out.println(thirdMax(nums));
    }


}
