package leet.weleet;

import java.util.ArrayList;
import java.util.HashMap;

public class Le350inter {

    public static int[] intersect(int[] nums1, int[] nums2) {

        HashMap<Integer,Integer> n1 = new HashMap<>();
        for (int i = 0 ; i < nums1.length;i++){
            n1.put(nums1[i],n1.getOrDefault(nums1[i],0)+1);
        }


        HashMap<Integer,Integer> n2 = new HashMap<>();
        for (int i = 0 ; i < nums2.length;i++){
            n2.put(nums2[i],n2.getOrDefault(nums2[i],0)+1);
        }


        ArrayList<Integer> itr  = new ArrayList<>();

            for (Integer k : n2.keySet()){
                if (n1.containsKey(k)){
                    int x = Math.min(n1.get(k),n2.get(k));
                    for (int i = 0 ; i < x ; i++){
                        itr.add(k);
                    }
                }

            }

            int arr[] = new int[itr.size()];
            for (int i = 0 ; i<itr.size();i++){
                arr[i] = itr.get(i);
            }

        return arr  ;
    }

    public static void main(String[] args) {

        int nums1[] = {1, 2, 2, 1}, nums2[]= {2, 2};
        System.out.println(intersect(nums1,nums2));
    }
}
