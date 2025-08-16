package leet.weleet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Le2215 {

    public static List<List<Integer>> findDifference(int[] nums1, int[] nums2) {

        List<List<Integer>> ans = new ArrayList<>();

        HashSet<Integer> x = new HashSet<>();
        for (int i = 0 ; i < nums1.length;i++){
            x.add(nums1[i]);
        }

        HashSet<Integer> y = new HashSet<>();
        for (int i = 0 ; i < nums2.length;i++){
            y.add(nums2[i]);
        }

        ArrayList<Integer> temp = new ArrayList<>();
        for (Integer k : x){
            if (!y.contains(k)){
                 temp.add(k);
            }
        }

        ArrayList<Integer> cemp = new ArrayList<>();
        for (Integer k : y){
            if (!x.contains(k)){
                 cemp.add(k);
            }
        }
        ans.add(temp);
        ans.add(cemp);

        return ans ;
    }

    public static void main(String[] args) {

        int nums1[]= {1,2,3}, nums2[] = {2,4,6};
        System.out.println(findDifference(nums1,nums2));
    }
}
