package leet.weleet;

import java.util.Arrays;

public class Le2614diagonalprime {


    public static boolean isprime(int x ){

        if (x <= 2  ) return false ;
        if (x == 2 ) return true ;
        if (x % 2 == 0 ) return false ;

        for (int i = 3 ; i <= Math.sqrt(x);i=i+2){
            if (x % i == 0 ){
                return false ;
            }
        }
        return true ;
    }

    public static int diagonalPrime(int[][] nums) {

         int n = nums.length ;
         int ans = 0 ;
        for (int i = 0 ; i  < nums.length ;i++){
            int j = n-i-1 ;
             if (isprime(nums[i][j])) {
                 ans = Math.max(ans,nums[i][j]);
             }
        }

        for (int i = 0 ; i < nums.length;i++){
            if (isprime(nums[i][i])) {
                ans = Math.max(ans,nums[i][i]);
            }
        }

        return  ans ;
    }


    public static void main(String[] args) {
         int nums[][] = {{1,2,3},
                        {5,6,7},
                        {9,10,11}};
        System.out.println(diagonalPrime(nums));
    }
}
