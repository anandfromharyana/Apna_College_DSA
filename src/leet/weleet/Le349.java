package leet.weleet;

import java.util.ArrayList;

public class Le349 {
    public static int[] intersection(int[] nums1, int[] nums2) {
//        int x = (nums1.length < nums2.length) ? nums1.length : nums2.length ;
//        int y = (nums1.length > nums2.length) ? nums1.length : nums2.length ;

        int x = nums1.length;
        int y = nums2.length;
        ArrayList<Integer> arr = new ArrayList<>();

        for (int i = 0 ; i < x ; i++){

            for (int j = 0 ; j < y ; j++){
                if (nums1[i] == nums2[j]){
                    arr.add(nums1[i]);
                    break;
                }

            }

         }

       Integer newarr[] = new Integer[arr.size()] ;
        arr.toArray(newarr);

        int size = arr.size();
        int arra[] = new int[size];


        for (int i = 0 ; i <size ; i++){
            arra[i] = newarr[i];
        }


        return arra;
    }

    public static void main(String[] args) {
       int [] nums1 = {1,2,2,1};
        int [] nums2 = {2,2};
        int[] res = intersection(nums1,nums2);

        for (int i = 0 ; i < res.length ; i++){
            System.out.print(res[i]);
        }
    }
}
