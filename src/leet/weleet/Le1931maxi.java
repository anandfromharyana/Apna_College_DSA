package leet.weleet;

public class Le1931maxi    {

//    public static int maxProductDifference(int[] nums) {
//        int nsize = nums.length ;
//        int l1 = Integer.MIN_VALUE ,l2 = Integer.MIN_VALUE ;
//        int s1 = Integer.MAX_VALUE,s2 = Integer.MAX_VALUE ;
//
//
//        for (int i = 0 ; i < nsize;i++){
//            l1 = Math.max(l1,nums[i]);
//            s1 = Math.min(s1,nums[i]);
//        }
//
//        for (int i = 0 ; i < nsize;i++){
//            int temp = nums[i];
//            if (temp == l1 || temp == s1){
//                continue;
//            }
//            l2 = Math.max(l2,nums[i]);
//            s2= Math.min(s2,nums[i]);
//
//        }
//        return l2*l1- s2*s1 ;
//    }

        public static int maxProductDifference(int[] nums) {
            int max1=0;
            int max2=0;
            int min1=Integer.MAX_VALUE;
            int min2=Integer.MAX_VALUE;
            for(int num:nums)
            {
                if(num>max1)
                {
                    max2=max1;
                    max1=num;
                }
                else if(num>max2)
                {
                    max2=num;
                }
            }
            for(int num:nums)
            {
                if(num<min1)
                {
                    min2=min1;
                    min1=num;
                }
                else if(num<min2)
                {
                    min2=num;
                }
            }
            return ((max1*max2)-(min1*min2));
        }


    public static void main(String[] args) {

//        int nums[] = {635,7712,3645,3270,7542,5729,5001,3729,3653,388,3165,6529,5379,4565,1138,4574,5754,8347,6549,8786,5426,453,1890,9174,6659,2533,3879,2663,2901,6756,407,2939,5443,6746,4066,4372,2609,1772,6268} ;
        int nums[] = {10,10,10,10};
        System.out.println(maxProductDifference(nums));
    }
}

// int max = Integer.MIN_VALUE ;
//        int min = Integer.MAX_VALUE ;
//        int nsize = nums.length ;
//
//
//         for (int i = 0 ; i < nsize ; i++) {
//
//            for (int j = 0 ; j < nsize ; j++){
//
//                if (i==j) continue;
//                int temp = nums[i] * nums[j];
//              //  System.out.println(temp);
//                min  = Math.min(min,temp);
//                max = Math.max(max,temp);
//            }
//        }
//
//        return max-min ;