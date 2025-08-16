package leet.weleet;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;

public class Le1636oeder  {

    public static int[] frequencySort(int[] nums) {

        int ans[]  = new int[nums.length];

        HashMap<Integer,Integer> hs = new HashMap<>();
        for (int i = 0; i < nums.length;i++){
            hs.put(nums[i],hs.getOrDefault(nums[i],0)+1);
        }
        System.out.println(hs);

        int x[][] = new int[hs.size()][2];
        int m = 0 ;
        for (Integer k : hs.keySet()){
            x[m][0] = k ;
            x[m][1] = hs.get(k);
            m++;
        } System.out.println(Arrays.deepToString(x));



        // sorting according to question

        for (int i = 0 ; i < x.length;i++){

            for (int j = i+1 ; j < x.length;j++){

                if (x[i][1] > x[j][1]){
                    int empt = x[i][1];
                    x[i][1] = x[j][1];
                    x[j][1] = empt  ;

                    int  mpt = x[i][0];
                    x[i][0] = x[j][0];
                    x[j][0] = mpt ;

                }else if (x[i][1] == x [j][1]){

                    if (x[i][0] < x[j][0]){
                        int empt = x[i][1];
                        x[i][1] = x[j][1];
                        x[j][1] = empt  ;

                        int  mpt = x[i][0];
                        x[i][0] = x[j][0];
                        x[j][0] = mpt ;
                    }

                }

            }

        }

        System.out.println(Arrays.deepToString(x));


        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        int c = 0 ;
        for (int a = 0 ; a < x.length ; a++){

            for (int b = 0 ; b < x[a][1];b++){
                ans[c] = x[a][0];
                c++;
            }
        }

        return ans ;
    }

    public static void main(String[] args) {
//            int  nums[] = {1, 1, 2, 2, 2, 3};
            int  nums[] = {-1,5,-6,-6,4,4,1,1,1};
        System.out.println(Arrays.toString(frequencySort(nums)));
    }
}
