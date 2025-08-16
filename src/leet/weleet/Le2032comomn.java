package leet.weleet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Le2032comomn   {

    public static List<Integer> twoOutOfThree(int[] nums1, int[] nums2, int[] nums3) {

        List<Integer> answer = new ArrayList<>();

        HashSet <Integer> a = new HashSet<>();
        HashSet <Integer> b = new HashSet<>();
        HashSet <Integer> c  = new HashSet<>();


        for (int i = 0 ; i < nums1.length ; i ++){
            a.add(nums1[i]);
        }  for (int i = 0 ; i < nums2.length ; i ++){
            b.add(nums2[i]);
        }  for (int i = 0 ; i < nums3.length ; i ++){
            c.add(nums3[i]);
        }

        int len = Math.min(a.size(),Math.min(b.size(),c.size()));
        // System.out.println(len);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);


        HashSet<Integer> t1 = new HashSet<>();
        for (Integer p : a){

            if (b.contains(p) || c.contains(p)){
                t1.add(p);
            }
        }

        HashSet<Integer> t2 = new HashSet<>();
        for (Integer q : b ){
            if (a.contains(q) || c.contains(q)){
                t2.add(q);
            }
        }
//        HashSet<Integer> t3 = new HashSet<>();
//        for (Integer r : c ){
//            if (c.contains(r) || a.contains(r)){
//                t3.add(r);
//            }
//        }

        System.out.println(t1);
        System.out.println(t2);
      //  System.out.println(t3);

        HashSet<Integer> ans = new HashSet<>();
        for (Integer k : t1){
            ans.add(k);
        }for (Integer k : t2){
            ans.add(k);
        }
//        for (Integer k : t3){
//            ans.add(k);
//        }
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println(ans);

        for (Integer k : ans){
            answer.add(k);
        }

        return answer ;
    }
    public static void main(String[] args) {

//        int[] nums1 = {1, 2, 2}, nums2 = {4,3,3}, nums3 = {5};
//
//        System.out.println(twoOutOfThree(nums1,nums2,nums3));


      String  s = "codeleet";
      int []indices = {4, 5, 6, 7, 0, 2, 1, 3};
        char ch[] = new char[100];

        for(int i = 0 ; i < indices.length ; i++){
            char t = s.charAt(i);
            int x = indices[i];
            ch[x] = t ;
        }

        StringBuilder ans = new StringBuilder();

        for(int i = 0 ; i < indices.length ; i ++){

                ans.append(ch[i]);

        }


    }
}
