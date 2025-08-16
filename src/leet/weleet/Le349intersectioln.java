package leet.weleet;

import java.util.ArrayList;
import java.util.HashSet;

public class Le349intersectioln {

    public static int[] intersection(int[] nums1, int[] nums2) {
        int ans[] = new int[1000];

        HashSet<Integer> hs1 = new HashSet<>();
        HashSet<Integer> hs2 = new HashSet<>();

        for(int i = 0 ; i < nums1.length ; i++){
            int x = nums1[i];
            hs1.add(x);
        }


        for(int i = 0 ; i < nums2.length ; i++){
            int x = nums2[i];
            hs2.add(x);
        }
        for (Integer l : hs1){
            ans[l] = 1 ;
        }


        ArrayList<Integer> as = new ArrayList<>();
        for (Integer l : hs2){
            if (ans[l] == 1 ){
                as.add(l);
            }
        }



        int x[] = new int[as.size()];

        for (int i = 0 ; i < as.size() ; i++ ){
            x[i] = (int) as.get(i);
        }
        return x;
    }


    public static void main(String[] args) {

    }
}
