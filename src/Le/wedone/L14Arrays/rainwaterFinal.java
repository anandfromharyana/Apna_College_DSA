package Le.wedone.L14Arrays;

public class rainwaterFinal {

    public static int trap(int[] height) {
        int n = height.length;
        if (n <= 2) {
            return 0; // Not enough space to trap water
        }

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        // Calculate left maximum for each index
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(leftMax[i - 1], height[i]);
        }

        // Calculate right maximum for each index
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(rightMax[i + 1], height[i]);
        }

        int trappedWater = 0;
        for (int i = 0; i < n; i++) {
            int minHeight = Math.min(leftMax[i], rightMax[i]);
            trappedWater += minHeight - height[i];
        }

        return trappedWater;
    }

    public static void main(String[] args) {
        int[] height = {2, 3, 4, 4, 3, 1, 2, 1, 5, 3, 7, 5, 6,3, 2, 3, 2, 1};
        int trappedWater = trap(height);
        System.out.println("Trapped rainwater: " + trappedWater);
    }
}
//}
//
//
//     public static int left(int axr[] , int l){
//
//         int ave[] = new int[2] ;
//          ave = axr ;
//        int leftmax = 0 ;
//
//        for (int i = 0; i <l  ; i ++){
//             leftmax = Integer.max(ave[i],ave[i+1]);
//            leftmax  = ave[i+1];
//         }
//
//        return leftmax;
//     }
//
//     public static int right(int axr[] , int l){
//         int ave[] = axr ;
//         int rightamx = 0 ;
//
//         for (int i = l  ; i < ave.length- 1 ; i ++){
//             rightamx = Integer.max(ave[i],ave[i+1]);
//             ave[i+1] = rightamx;
//         }
//
//         return rightamx;
//     }
//
////
////    public static void rainwater(int water[]){
////
////
////
////        int vol = 0 ;
////
////        for (int i = 1 ; i <= water.length - 2 ; i++){
////
////           vol = vol +   average(water , i )  - water[i] ;
////
////        }
////
////
////    }
//
//
//    public static void main(String[] args) {
//        int tri[] = {2, 3, 4, 4, 3, 1, 9, 1, 5, 3, 6, 5, 3, 2, 3, 2, 1};
//
//        left(tri,6);
//
//    }
//}
