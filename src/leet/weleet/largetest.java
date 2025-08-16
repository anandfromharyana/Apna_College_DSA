package leet.weleet;
import java.lang.Integer;

public class largetest {

    public static int[]  reverseint(int x ){
         int y = 0 ;
         int count = 0 ;

        for (  int i = 0 ; x > 0 ; i++){
            int num = x%10 ;
            y = num;
            x = x / 10 ;
            count++;
        }
        int nn[] = new int[2];
        nn[0] = y ;
        nn[1] = count ;

        return  nn  ;


    }

    public static void main(String[] args) {
        //int [] num = {1113 , 111311 , 813 , 90, 91 ,1114,1115, 1111119};
        //  int [] num = { 500 ,100 ,600 ,200  ,400,300 };
          int [] num = {3, 30,34,5,9 };
//        int num[] = {88,8,87,85,89,7,79,78,77,76,70,80};
        int len = num.length ;
        int [] aum = new int[len] ;
        int [] count = new int[len];

        for (int i = 0 ; i < len ; i++){
            int nn[] = reverseint(num[i]) ;
            aum[i] = nn[0];
            count[i] = nn[1];
        }


        for (int i = 0 ; i < len ; i++){
            for (int j = 0 ; j < len -1 ; j++){

                if (aum[j+1] > aum[j]){
                    int temp = aum[j+1];
                    aum[j+1] = aum[j];
                    aum[j] = temp ;

                    int t2 = num[j+1];
                    num[j+1] = num[j];
                    num[j] = t2 ;

                    int t3 = count[j+1];
                    count[j+1] = count[j];
                    count[j] = t3 ;
                } else if (aum[j] == aum[j+1]) {
                    if (count[j] > count[j+1]){
                        int temp = aum[j+1];
                        aum[j+1] = aum[j];
                        aum[j] = temp ;

                        int t2 = num[j+1];
                        num[j+1] = num[j];
                        num[j] = t2 ;

                        int t3 = count[j+1];
                        count[j+1] = count[j];
                        count[j] = t3 ;
                    } else if (count[j] == count[j+1]) {
                        if (num[j] < num[j+1]){
                            int temp = aum[j+1];
                            aum[j+1] = aum[j];
                            aum[j] = temp ;

                            int t2 = num[j+1];
                            num[j+1] = num[j];
                            num[j] = t2 ;

                            int t3 = count[j+1];
                            count[j+1] = count[j];
                            count[j] = t3 ;
                        }

                    }

                }
            }
        }

        System.out.println();
        for (int i = 0 ; i <len ;i++){
            System.out.print(aum[i]+" ");
        }
        System.out.println();
        for (int i = 0 ; i <len ;i++){
            System.out.print(count[i]+" ");
        }

        System.out.println();
        for (int i = 0 ; i <len ;i++){
            System.out.print(num[i]+" ");
        }

    }
}









//
//
//  class largest2 {
//    public static void main(String[] args) {
//      //  int [] num = {1113 , 111311};
//        int [] num = {1113 , 111311 , 813 , 9, 90 , 1111119};
//      //  String[] sum = new String[num.length];
//        int[] value = new int[num.length];
//
////        for (int i = 0 ; i < sum.length; i++){
////            sum[i] = ""+num[i];
////
////        }
// //
////        for (int i = 0 ; i < value.length ; i++){
////            int temp = num[i];
////            int total = 0 ;
////
////            while (temp > 0){
////                total = total + temp%10 ;
////                temp = temp/10 ;
////            }
////
////            value[i] = total ;
////        }
//
//        for (int i = 0 ; i < value.length ;i++){
//            System.out.print(num[i]);
//        }
////        for (int j : value) {
////            System.out.print(j);
////        }
//
//
//
//     }
//
//}
//
//
//
//
//
//
//
//
//
//
//
//
//
//
////
////    public static void main(String[] args) {
////        int nums[] = {1113,111311};
////        String st [] = new String[nums.length ];
////
////        int sum[] = new int[nums.length];
////
////
////
////        for (int i = 0 ; i <st.length ; i++){
////            String ss = ""+nums[i];
////            st[i]  =  ss ;
////        }
////
////        for (int i = 0 ; i < sum.length ; i++){
////            int no = nums[i] ;
////            int som = 0 ;
////            for (int j = 0 ; no < 0 ; j++){
////
////            }
////        }
////        for (int i = 0 ; i <nums.length;i++){
////            System.out.print(st[i]);
////        }
////
////    }




// leetcode edit krna h

//  class Solution {
//    public String largestNumber(int[] nums) {
//        larger lr = new larger();
//        nums = larger.largest(nums) ;
//        String str = new String("");
//
//
//        for (int i = 0 ; i <nums.length ;i++){
//
//            str = str+nums[i];
//        }
//        return str ;
//
//    }
//}
//
//public class larger {
//
//    public static int[]  reverseint(int x ){
//         int y = 0 ;
//         int count = 0 ;
//
//        for (  int i = 0 ; x > 0 ; i++){
//            int num = x%10 ;
//            y = num;
//            x = x / 10 ;
//            count++;
//        }
//        int nn[] = new int[2];
//        nn[0] = y ;
//        nn[1] = count ;
//
//        return  nn  ;
//
//
//    }
//
//    public static int[] largest(int num[]) {
//       // int [] num = {1113 , 111311 , 813 , 90, 91 ,1114,1115, 1111119};
//        //  int [] num = { 500 ,100 ,600 ,200  ,400,300 };
//        int len = num.length ;
//        int [] aum = new int[len] ;
//        int [] count = new int[len];
//
//        for (int i = 0 ; i < len ; i++){
//            int nn[] = reverseint(num[i]) ;
//            aum[i] = nn[0];
//            count[i] = nn[1];
//        }
//
//
//        for (int i = 0 ; i < len ; i++){
//            for (int j = 0 ; j < len -1 ; j++){
//
//                if (aum[j+1] > aum[j]){
//                    int temp = aum[j+1];
//                    aum[j+1] = aum[j];
//                    aum[j] = temp ;
//
//                    int t2 = num[j+1];
//                    num[j+1] = num[j];
//                    num[j] = t2 ;
//
//                    int t3 = count[j+1];
//                    count[j+1] = count[j];
//                    count[j] = t3 ;
//                } else if (aum[j] == aum[j+1]) {
//                    if (count[j] > count[j+1]){
//                        int temp = aum[j+1];
//                        aum[j+1] = aum[j];
//                        aum[j] = temp ;
//
//                        int t2 = num[j+1];
//                        num[j+1] = num[j];
//                        num[j] = t2 ;
//
//                        int t3 = count[j+1];
//                        count[j+1] = count[j];
//                        count[j] = t3 ;
//                    } else if (count[j] == count[j+1]) {
//                        if (num[j] < num[j+1]){
//                            int temp = aum[j+1];
//                            aum[j+1] = aum[j];
//                            aum[j] = temp ;
//
//                            int t2 = num[j+1];
//                            num[j+1] = num[j];
//                            num[j] = t2 ;
//
//                            int t3 = count[j+1];
//                            count[j+1] = count[j];
//                            count[j] = t3 ;
//                        }
//
//                    }
//
//                }
//            }
//        }
//
//        // System.out.println();
//        // for (int i = 0 ; i <len ;i++){
//        //     System.out.print(aum[i]+" ");
//        // }
//        // System.out.println();
//        // for (int i = 0 ; i <len ;i++){
//        //     System.out.print(count[i]+" ");
//        // }
//
//        // System.out.println();
//        // for (int i = 0 ; i <len ;i++){
//        //     System.out.print(num[i]+" ");
//        // }
//
//        return num ;
//
//    }
//}
