package leet.weleet;

public class Le3356 {

    public static boolean iszero(int nums[]){

        for (int i = 0 ; i < nums.length;i++ ){
            if (nums[i]!=0){
                return false;
            }
        }

        return true ;
    }

    public static int minZeroArray(int[] nums, int[][] queries) {
        if (iszero(nums)){
            return 0 ;
        }


        for (int i = 0; i < queries.length ; i++) {
            int l = queries[i][0];
            int r = queries[i][1];
            int val = queries[i][2];


            for (int j = l; j <= r; j++) {
              //  System.out.print(nums[j]+" ");

                if (nums[j] <= val) {
                    nums[j] = 0 ;
                }else {
                    nums[j] -= val ;
                }

            }
            //System.out.println();
            if (iszero(nums)){
                return i+1;
            }

        }

        return -1;
    }


    public static void main(String[] args) {

        int nums[] = {2, 0, 2}, queries[][] = {{0,2,1},{0,2,1},{1,1,3}};
        System.out.println(minZeroArray(nums,queries));
    }
}
