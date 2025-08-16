package leet.weleet;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.TreeMap;

public class Le2570merge {
    public static int[][] mergeArrays(int[][] nums1, int[][] nums2) {

         TreeMap<Integer,Integer> hm = new TreeMap<>();

        for (int i = 0 ; i < nums1.length;i++){
            hm.put(nums1[i][0],nums1[i][1]);


        }
        System.out.println(hm);
        for (int i = 0 ; i < nums2.length;i++){

            if (hm.containsKey(nums2[i][0])){
                hm.put(nums2[i][0],nums2[i][1]+hm.get(nums2[i][0]));
            }else {
                hm.put(nums2[i][0],nums2[i][1]);
            }

        }
        System.out.println(hm);
        System.out.println(hm);
        System.out.println(hm);
        System.out.println(hm);
        System.out.println(hm);
        System.out.println(hm);
        System.out.println(hm);

        int ans[][] = new int[hm.size()][2];

        int i = 0 ;
        for (Integer k : hm.keySet()){
            ans[i][0] = k ;
            ans[i][1] = hm.get(k);
            i++;
        }

        return ans;
    }
    public static void main(String[] args) {

        int nums1[][] = {{1,2},{2,3},{4,5}}, nums2[][] = {{1,4},{3,2},{4,1}};
        System.out.println(Arrays.toString(mergeArrays(nums1,nums2)));
    }
}
