package leet.weleet;
import java.util.*;
public class Le226majorityelement  {

    public static List<Integer> majorityElement(int[] nums) {
        int n = nums.length ;

        List<Integer> list = new ArrayList<>();
        LinkedHashMap<Integer,Integer> hml = new LinkedHashMap<>();

        for (int i = 0 ; i < n ; i ++){
            if ( hml.containsKey(nums[i])){
                hml.put(nums[i],hml.get(nums[i])+1) ;
            }else {
                hml.put(nums[i],1);
            }
        }
//        Integer x =   hml.get(nums[i]) ;
//
//        if(x==null) continue;
//        if (  x > n/3  ){
//            list.add(nums[i]);
//        }

        Set<Integer> key = hml.keySet();
         for (Integer k : key ){
             if (hml.get(k) > n/3){
                 list.add(k);
             }
         }

        return list ;
    }
    public static void main(String[] args) {
        int nums[] = {3,2,3};
        System.out.println(majorityElement(nums));
    }
}
