package Le.L24arraylist;

public class Mostwater {
    public static  int maxarea(int[] height){
        int vol = 0 ;

        int li = 0;
        int ri = height.length-1  ;
        int newvol = 0 ;


        while (li<ri){
            int left = height[li];
            int right = height[ri] ;

            newvol = Math.min(left,right) * (ri-li ) ;
            vol = Math.max(vol,newvol);

            if (left<right){
                li++;
            }else {
                ri-- ;
            }


        }


        return  vol ;
    }

    public static void main(String[] args) {
        int[] height  = {1,1} ;
//        int[] height  = {1,8,6,2,5,4,8,3,7} ;
        System.out.println(maxarea(height));


    }

}
//    // 2 pointer approach
//    public static int maxwater(ArrayList<Integer> tray){
//        int vol = 0 ;
//
//        int li = 0;
//        int ri = tray.size()-1 ;
//        int newvol = 0 ;
//
//
//        while (li<ri){
//            int left = tray.get(li);
//            int right = tray.get(ri) ;
//
//            newvol = Math.min(left,right) * (ri-li) ;
//            vol = Math.max(vol,newvol);
//
//               if (left<right){
//                   li++;
//               }else {
//                   ri-- ;
//               }
//
//
//        }
//
//
//        return  vol ;
//    }
//
//
//    public static void main(String[] args) {
//        ArrayList<Integer> height = new ArrayList<>();
////        height.add(1);
////        height.add(1);
//        height.add(1);
//        height.add(8);
//        height.add(6);
//        height.add(2);
//        height.add(5);
//        height.add(4);
//        height.add(8);
//        height.add(3);
//        height.add(7);
//
//        System.out.println(maxwater(height));
//    }
//
//}

//     sigle pointer and time complexity is O(N*N)
//    public  static int maxwater(ArrayList<Integer> tray){
//
//        int siz = tray.size();
//        int vol = 0 ;
//        for (int i = 0 ; i <siz ; i++){
//            int left = tray.get(i);
//            for (int j = i ; j<siz;j++){
//                int right = tray.get(j);
//
//                int high = Math.min(left,right);
////                int width = j - i  ;
//
//                int newvol = high*width ;
//                vol = Math.max(vol,newvol);
//
//            }
//        }
//
//        return vol ;
//    }





//public static void main(String[] args) {
 //    int[] height  = {1,8,6,2,5,4,8,3,7} ;
////       int[] height  = {1,1} ;
//    int l = height.length ;
////        System.out.println(l);
////        int volume = 0 ;
//    int oldvol = 0;
//    for (int i = 0 ;i < l ; i++ ){
//        int le = height[i] ;
//        for (int j = i ; j < l ; j++){
//            int ri = height[j] ;
//
//            int high = Math.min(le,ri);
//            int width = (j - i)  ;
//            int newvol = high*width ;
//            oldvol = Math.max(newvol,oldvol) ;
//        }
//    }
//    System.out.println(oldvol);
//
//}