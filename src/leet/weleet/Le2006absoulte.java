package leet.weleet;

import java.util.TreeMap;

public class Le2006absoulte {
    public static int countKDifference(int[] nums, int k) {
        int ans = 0 ;
        int len = nums.length   ;

        TreeMap<Integer,Integer> tm = new TreeMap<>();
        for (int i = 0; i < len; i++) {
            tm.put(nums[i],tm.getOrDefault(nums[i],0)+1);
        }

        for (Integer i : tm.keySet()){
           int pos = i + k ;
           int neg = i - k ;

           if (pos < 0 ) pos = - pos ;
           if (neg < 0 ) neg = - neg ;
            if (tm.containsKey(pos) ){
                if (tm.get(pos) > 1 ){
                    ans = ans + tm.get(pos);
                }else {
                    ans++;
                }
            } else if ( tm.containsKey(neg)) {
                if (tm.get(neg) > 1 ){
                    ans = ans + tm.get(neg);
                }else {
                    ans++;
                }
            }
        }
        return ans ;
    }
    public static void main(String[] args) {
        int nums[] = {1, 2, 2, 1}, k = 1 ;
//        int nums[] = {3,2,1,5,4}, k = 2 ;
        System.out.println(countKDifference(nums,k));
    }
}
















//for (int i = 0; i < len ; i++) {
//
//            int temp = nums[i];
//            for (int j = i; j < len; j++) {
//
//                if (i==j){
//                    continue;
//                }
//                int nent = nums[j];
//
//                if (temp - nent == k   ){
//                    ans++;
//                }else if (temp - nent == -k ){
//                    ans++;
//                }
//            }
//        }