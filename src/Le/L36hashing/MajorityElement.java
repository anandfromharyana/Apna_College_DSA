package Le.L36hashing;

import java.util.HashMap;

public class MajorityElement {


    // number of
    // frequency   -----> Hashmap is used


    public static void main(String[] args) {
        int nums[] = {2,5,5,5,2,3,4,2,3,2,4,2};

        HashMap<Integer,Integer> hm = new HashMap<>();




        for (int i = 0 ; i < nums.length;i++){
            if (hm.containsKey(nums[i])){
                hm.put(nums[i],hm.get(nums[i])+1);
            }else {
                hm.put(nums[i],1);
            }
            if (hm.get(nums[i]) == 2 ){ // majority
                System.out.println(nums[i]);
            }

        }

        System.out.println(hm);
    }
}
