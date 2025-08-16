package leet.weleet;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.TreeSet;

public class Le1367 {

    public static int maxWidthOfVerticalArea(int[][] points) {


        TreeSet<Integer> x = new TreeSet<>();
         for (int i = 0 ; i < points.length; i++){
             x.add(points[i][0]);
        }

         int max = 0 ;
         int temp[] = new int[x.size()];
         int i = 0 ;
         for (Integer k : x ){
             temp[i] = k ;
             i++;
         }


         for (int j = 0 ; j < temp.length-1;j++){
             int diff = temp[j] - temp[j+1];
             if (diff < 0 ){
                 diff = - diff ;
             }

             max = Math.max(diff,max);
         }
        System.gc();
        return max ;
    }
    public static void main(String[] args) {

        int points[][] =  {{8,7},{9,9},{7,4},{9,7}};
        System.out.println(maxWidthOfVerticalArea(points));
    }
}
