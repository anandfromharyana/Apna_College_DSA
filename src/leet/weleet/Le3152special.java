package leet.weleet;

public class Le3152special {


    public static boolean check(boolean nums[] , int a , int b ){

        for (int i = a ; i < b ; i++){
           if (nums[i] == nums[i+1]){
                   return false ;
            }
        }
        return true ;
    }
    public static boolean[] isArraySpecial(int[] nums, int[][] queries) {

        boolean ans[] = new boolean[queries.length];
        boolean venod[] = new boolean[nums.length];

        for (int i = 0 ; i < venod.length;i++){
            if (nums[i] % 2 == 0){
                venod[i] = true ;
            }else venod[i] = false ;
        }

        for (int i = 0 ; i < queries.length;i++){
            ans[i] = check(venod,queries[i][0],queries[i][1]);
        }

        return ans ;
    }


    public static void main(String[] args) {

    }
}
