package leet.weleet;

import java.util.HashMap;

public class Le2275larger {
    public static int largestCombination(int[] num) {

        int ans = 0 ;
        int n = num.length;
        HashMap<Integer,Integer> hm = new HashMap<>();

//        ArrayList a = new ArrayList();
//        a.add(i);
//
//         a.stream().toList()
//               int[] x =  a.toArray();





              for (int i = 0 ; i <n ; i ++){
            for (int j = i ; j < n ; j++) {
                 
                for (int k = i ; k < j ;k++){

                   //System.out.print(bitmsk+" ");
                }
                System.out.println();
            }
             System.out.println();
        }

        return ans ;
    }

    public static void main(String[] args) {
       int[] candidates = {16, 17, 71, 62, 12, 24, 14};

//        System.out.println(16 & 17 & 62 & 24);
        System.out.println(largestCombination(candidates));
    }
}
