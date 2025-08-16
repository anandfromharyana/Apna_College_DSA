package Le.L21divideAndConquer;

public class Mergeesort {

    public static void conquer(int arr[],int si ,int mid ,int ei){
        int merger[] = new int[ei-si+1] ;
        int indx1 = si ;
        int indx2 = mid+1 ;
        int x = 0 ;

        while (indx1  <= mid && indx2 <= ei){
            if (arr[indx1] <= arr[indx2]){
                merger[x++] = arr[indx1++] ;
            }else {
                merger[x++] = arr[indx2++] ;
            }
        }

        while (indx1 <= mid){
            merger[x++] = arr[indx1++] ;
        }
        while (indx2 <= ei){
            merger[x++] = arr[indx2++];
        }

        for (int i = 0 , j = si ; i < merger.length ;  i++,j++){
            arr[j] = merger[i];
        }

    }

    public static void divide(int arr[] , int si , int ei){
        if (si>=ei){
            return;
        }

      int mid = si + (ei-si)/2 ;
      divide(arr,si,mid);
      divide(arr,mid+1,ei);

      conquer(arr,si,mid,ei) ;


    }

    public static void main(String[] args) {
         int arr[] = {5,6,7,1,3,2,8};
         int n = arr.length ;


         divide(arr,0 , n-1);

         for (int i = 0 ; i < n ; i++){
             System.out.print(arr[i]+"");
         }
    }
}























































//    public static void sort(int arr[] , int si , int ei){
//        if (si  == ei){
//            return;
//        }
//
//        int mid = si + (ei - si) / 2 ;
//
//        sort(arr,si,mid);  // left
//        sort(arr,mid+1,ei); // right
//        merg(arr ,si,mid,ei);
//
//    }
//
//    public static void merg(int arr[] , int si , int mid , int ei){
//        int[] temp = new int [ei-si+1];
//        int i = si ;
//        int j = mid + 1 ;
//        int k = 0 ;
//
//        while (i <= mid && j <= ei) {
//
//            if (arr[i] < arr[j]) {
//                temp[k] = arr[i];
//                i++;
//            } else {
//                temp[k] = arr[j];
//                j++;
//            }
//            k++;
//            while (i <= mid) {
//                temp[k++] = arr[i++];
//
//            }
//
//            while (j <= ei) {
//                temp[k++] = arr[j++];
//            }
//
//            for (k = 0, i = si; k < temp.length - 1 ; k++, i++) {
//                temp[k++] = arr[i++]; // ?
//            }
//        }
//
//    }
//
//    public static void main(String[] args) {
//        int arr[] = {4,3,6,2,7,2,8} ;
//        sort(arr,0,arr.length-1);
//        for (int ll = 0 ; ll < arr.length ;ll++){
//            System.out.print(arr[ll]+" ");
//
//        }
////        for (int i = 0 ; i < arr.length ; i++){
////            System.out.print(arr[i]+" ");
////
////        }
//
//
////        int i = 0 ;
////        System.out.println(i++);
////        System.out.println(++i);
//    }
//}