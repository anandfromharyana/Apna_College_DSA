package leet.weleet;

public class Le1995qudra {
    public static int countQuadruplets(int[] nums) {

        int ans = 0 ;

         for (int i = 0; i < nums.length-3; i++) {

            for (int j = i+1; j < nums.length-2; j++) {

                for (int k = j+1; k < nums.length-1; k++) {

                    for (int l = k+1; l < nums.length; l++) {
                        if (nums[i]+nums[j]+nums[k] == nums[l]){
                            ans++;
                        }
                    }

                }
            }
        }
        return  ans;
    }
    public static void main(String[] args) {

       int nums[] = {9,6,8,23,39,23};
        System.out.println(countQuadruplets(nums));
    }
}


////
//LinkedHashMap<Integer,Integer> hm = new LinkedHashMap<>();
//
//        for (int i = 0 ; i < nums.length; i++){
//        hm.put(nums[i],1);
//        }
//int i = 0 ;
//
//        for (Integer k : hm.keySet()){
//nums[i] = k ;
//i++;
//        System.out.println(nums[i]);
//        }
//        int a , b , c , d = 0 ;
//        for (Integer k : hm.keySet()){
//            a = k ;
//            b = k+1 ;
//            c = k + 2 ;
//            d = k + 3 ;
//            System.out.println(b);
//
//            if ((a+b+c )== d ){
//                System.out.println(a+" "+b+" "+c+" = "+d);
//                ans++;
//            }
//        }







//LinkedHashMap<Integer,Integer> hm = new LinkedHashMap<>();
//
//        for (int i = 0 ; i < nums.length;i++){
//            hm.put(nums[i],hm.getOrDefault(nums[i],0)+1);
//        }
//        System.out.println(hm);
//
//        int temp[] = new int[hm.size()];
//
//        int i = 0 ;
//        for(Integer k : hm.keySet()){
//            temp[i] = k ;
//            i++;
//        }
//
//        int a , b ,c ,d = 0 ;
//        for (int j = 0; j < hm.size()-3; j++) {
//            a = temp[j];
//            b = temp[j+1];
//            c = temp[j+2];
//            d = temp[j+3];
//
//            if ((a+b+c) == d ){
//                if (hm.get(a) > 1 ){
//                    ans = ans + hm.get(a)-1;
//                }
//                if (hm.get(b)>1 ){
//                    ans = ans + hm.get(b)-1;
//                }
//                if (hm.get(c)>1){
//                    ans = ans + hm.get(c)-1;
//                }
//                if (hm.get(d)>1){
//                    ans = ans + hm.get(d)-1;
//                }
//                ans++;
//            }
//         }