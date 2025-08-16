package leet.weleet;

import Le.wedone.Lect10.Reverse;

import java.util.Objects;

public class Le179largest {
    public static void main(String [] srgs) {
        int nums []  = {111311, 1113 } ; //{3, 30, 33434, 5, 9};
        double st [] = new double[nums.length ];
        int max = 0 ;



        for (int i = 0 ; i < nums.length ; i++){
             max = Integer.max(max,nums[i]);
        }

        String ss = ""+max;
        double mm = ss.length() ;
//        System.out.println(mm);

        for (int i = 0 ; i < st.length ; i++){

            String qq = ""+nums[i];
            double ee = mm - qq.length() ;

            st[i] = nums[i]*( Math.pow(10,ee));
//            System.out.println(st[i]);
        }

        for (int i = 0 ; i < st.length ; i++){
            for (int j = 1 ; j < st.length ; j++){

                if (st[j-1] < st[j]){

                    double temp = st[j-1];
                    st[j-1] = st[j] ;
                    st[j]  = temp ;

                     int temp2 = nums[j-1];
                    nums[j-1] = nums[j] ;
                    nums[j]  = temp2 ;


                }

            }
        }
        for (int i = 0 ; i <nums.length;i++){
            System.out.print(nums[i]);
        }

    }
}

//
//        for (int i = 0 ; i < nums.length ; i++ ){
//
//             for (int j = 1 ; j <nums.length ; j++){
//
//                String str = ""+nums[j] ;
//                double n =  mm - str.length()-1;
//               // double y = nums[j] / Math.pow(10,n);
//                double y = nums[j] *( Math.pow(10,n) );
//
//
//
//
//
//                String str2 = ""+nums[j-1] ;
//                double n2 = mm - str.length();
//
//               // double y2 = nums[j-1] / Math.pow(10,n2);
//                double y2 = nums[j-1] * Math.pow(10,n2);
//
//                if (y < y2 ){
//
//                    int temp = nums[j];
//                    nums[j] = nums[j-1];
//                    nums[j-1] = temp;
//
//                }
//            }
//        }


//               if (  x / Math.pow(10,n) > 5 ){
//                    System.out.println(i);
//                }


// System.out.println(str.length());
//  System.out.println(str);

//            for (int j = i ; j < nums.length ; j++){
//
//
//            }

//        double nums []  = {3, 30, 34, 5, 9};
        //        for (int i = 0 ; i <nums.length ; i++){
//
//            for (int j = 0 ; nums[i] > (double) 0; j++){
//                nums[i] = nums[i]/(double) 10 ;
//            }
//
//        }
//        System.out.println("hey");
//
//
//        String ch = ""+ff[2] ;
//        System.out.println(ch);

//        for (int i = 0 ; i <nums.length ; i++){
//
//            for (int j = 0 ; j <4 ; j++){
//                nums[j] = nums[j] / 10 ;
//            }

//            System.out.println();
//
//        }
//
//    }



//    System.out.println(3/10 == 30/100);
//   0.9
//   0.5
//   0.34
//   0.3
//   0.30








 //   int [] nums = {11,54,92,8,6,65};
//        StringBuilder str = new StringBuilder(nums[0]);
//        String ss = "vgfg";
//        ss.concat("fgf fg ");
//
//        System.out.println(ss);
//
//        for(int i = 1 ; i <= nums.length -1 ; i++){
//            str.append(nums[i]) ;
//            if (str.charAt(i) > str.charAt(i-1)){
//                char a = str.charAt(i) ;
//                char b = str.charAt(i-1) ;
//                char temp = a ;
//                a = b;
//                b = temp ;
//
////                 str.charAt(i) = b ;
////                 str.charAt(i-1) = a ;
//
//
//
//            }
//        }
//        str.toString();
//         System.out.println(str.charAt(3));
//
