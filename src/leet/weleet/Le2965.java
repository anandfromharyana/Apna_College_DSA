package leet.weleet;

import java.util.Arrays;
import java.util.HashMap;
import java.util.TreeMap;

public class Le2965 {



    public int[] findMissingAndRepeatedValues(int[][] grid) {

        int ans[] = new int[2];
        int a = 0 ;
        int b = 0 ;

        int n = grid.length;
        TreeMap<Integer,Integer> hs = new TreeMap<>();

        int count = 1 ;
        int max = n*n;
        for (int i = 0 ; i < n ; i ++){

            for (int j = 0 ; j < n ; j++){
                hs.put(grid[i][j],hs.getOrDefault(grid[i][j],0)+1);
                if (hs.get(grid[i][j]) == 2 ){
                    a = grid[i][j];
                }

            }
        }
       for (int i = 1 ; i < max ; i++){
           if (!hs.containsKey(i)){
               System.out.println(i);
               b = i ;
               break;
           }
       }

        ans[0] = a ;
        ans[1] = b ;
        return ans ;
    }

    public static void main(String[] args) {

    }
}
