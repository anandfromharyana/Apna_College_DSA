package As.A15Sorting;
  //   {3, 6, 2, 1, 8, 7, 4, 5, 3, 1}   in descending order

public class selection {
    public static void main(String[] args) {
        int select[] = {3, 6, 2, 1, 8, 7, 4, 5, 3, 1} ;


        for (int i = 0 ; i <=select.length-1 ; i++){
            int max = Integer.MIN_VALUE;
            int x = 0 ;  // stores the value of maximum element's index
            for (int j = i ; j <=select.length-1 ; j++){

                if (max<select[j]){
                   max = select[j] ;
                   x = j ;
                }

            }
                int temp = select[i];
                select[i] = select[x] ;
                select[x] = temp;

        }

        for (int i = 0 ; i <= select.length-1 ; i++ ){
            System.out.print(select[i]);
        }
    }
}





//       // int max = Integer.MIN_VALUE;
//        int max = select[0] ;
//        int nya[] = new int[select.length-1];

//        for (int i = 0 ; i <=select.length-1 ; i++){
//             for (int j = i ; j <= select.length-1 ; j++){
//                 //
//             }
//        }
//
//        for (int i = 0 ; i <= nya.length-1 ; i++){
//            System.out.print(nya[i]);
//        }
//
