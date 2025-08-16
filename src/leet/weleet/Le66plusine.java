package leet.weleet;

import java.util.Arrays;

public class Le66plusine {
    public static int[] plusOne(int[] digits) {
        int n =  digits.length;

        //int count = n ;
        for (int i = n-1 ; i>=0 ;i--){
            if (digits[i] == 9 ){
                digits[i] = 0 ;
               // count--;
                 if (i == 0 ){
                     digits = new int[n+1];
                     digits[0] = 1 ;
                     return digits;   
                 }
            }else {
                digits[i] = digits[i]+1;

                break;
            }

        }

//        if (count == 0 ){
//            int a[] = new int[n+1];
//            a[0] = 1 ;
//            for (int i = 1 ; i < n ; i++){
//                a[i] = 0 ;
//            }
//             return a ;
//        }
//
        return digits;
    }

    public static void main(String[] args) {
       int [] digits = {9,9,9};
        System.out.println(Arrays.toString( plusOne(digits) ) );
    }
}
       //  int ten = 1  ;
//
//        for(int i = n-1 ; i >=0 ; i--){
//            ans = ans + (digits[i])*ten;
//            ten = ten*10;
//        }
//        ans = ans+1;
//        if(ans % 9 == 0 ){
//
//
//        }
//
//        ArrayList<Integer> a = new ArrayList<>();
//        while(ans > 0 ){
//            a.add(ans%10);
//            ans = ans/10;
//        }
//
//        return  a.toArray();