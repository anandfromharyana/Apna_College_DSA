package Practice.Lab;
//add element in a sorted array and count how many switches we have to do inorder to place in its place.

public class ArraySwapcount {
    public static void main(String[] args) {
        int array[] = { 2,4,6,8,10,14,16,18};
        int arr2[] = new int[array.length+1];

        int x = 9 ;

        for (int i = 0 ; i < arr2.length ; i++){

           if (i == arr2.length -1 ) {
               arr2[i] = x ;
               break;
           }else {
               arr2[i] = array[i] ;
           }
        }
        // sorting
         int nn = 0 ;
        for (int i = 0 ; i < arr2.length ; i++){

                if (arr2[arr2.length-1] <= arr2[i]  && i != args.length-1){
                    for (int j = i  ; j < arr2.length ; j++){
                        //arr2[j] =
                        int temp = arr2[arr2.length-1] ;
                        arr2[arr2.length-1] = arr2[j] ;
                        arr2[j] = temp ;
                        nn++;
                }
            }
        }
        // printing the new formed array
            for (int j = 0 ; j < arr2.length ; j++){
                System.out.print(arr2[j] + " ");
            }
        System.out.println();
        System.out.println(" no. of itreation : " + nn);
    }

}
