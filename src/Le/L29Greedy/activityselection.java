package Le.L29Greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

public class activityselection {


    public static void main(String[] args) {

        int start[] = {1,2,0,5,8,5,4};
        int end[]   = {2,4,6,7,9,9,5};

        for (int i = 0; i < start.length; i++) {

            for (int j = i+1; j < start.length; j++) {

                if (start[i] > start[j]){
                    int temp = start[i];
                    start[i] = start[j];
                    start[j] = temp ;

                    int te  = end[i];
                    end[i] = end[j];
                    end[j] = te ;

                }
            }
        }
        System.out.println(Arrays.toString(start));
        System.out.println(Arrays.toString(end));



    }
}



// System.out.println(Arrays.toString(start));
//
//        ArrayList<Integer> ans = new ArrayList<>() ;
//
//        int maxact = 1 ;
//        ans.add(0);
//
//        int lastend = end[0] ;
//
//        for (int i = 1 ; i < end.length ; i++){
//            if (start[i] >= lastend){
//                maxact++ ;
//                ans.add(i);
//                lastend = end[i] ;
//            }
//        }
//        System.out.println(maxact);
//
//        System.out.println(ans.toString());
//
//        for (int i = 0 ; i <ans.size()  ; i++ ){
//            System.out.print(" A" + ans.get(i));
//        }
//
//        // extra
//        // lambda function -->> short form
//        // comparator : it an interface in java used for the sorting java objects
//
//        int aaaa[][] = {{1, 2, 0, 5, 8, 5,4}, {2, 4, 6, 7, 9, 9 ,5} };
//        Arrays.sort(aaaa , Comparator.comparing(ooo -> ooo[2]));
//        System.out.println();
//
//        System.out.println(Arrays.toString(aaaa[1]));