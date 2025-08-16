package Le.wedone.L14Arrays;

public class ReverseArray
 {
    public static void Reverse(int arr[]){

        int l = arr.length - 1 ;
        int lim = arr.length / 2 ;

        for (int i = 0 ; i < lim ; i ++ ){
            int temp = arr[i];
            arr[i] = arr[l-i];
            arr[l-i] = temp ;

        }

        for (int i = 0 ; i < arr.length ; i++){

            System.out.print(arr[i] + " ");
        }





    }



    public static void main(String[] args) {

        int array [] = { 1,2,3,4,5,6,7,8,9};
      //  System.out.println(array);

        Reverse(array);


    }

}






//
//{
//    public static void rearry(int arr[]){
//        int limit = arr.length -1;
//        int rev[]  = new int[arr.length];
//        for (int i = 0 ; i <= limit ; i++){
//            rev[i] =arr[limit-i] ;
//        }
//        for (int i = 0 ; i <=limit ; i++){
//            System.out.println(rev[i]);
//        }
//    }
//    public static void main(String[] args) {
//        int arrar[] = { 1 , 2 ,3 ,4 ,5, 6 ,7 ,8 ,9, 10};
//       rearry(arrar);
//    }
//}
