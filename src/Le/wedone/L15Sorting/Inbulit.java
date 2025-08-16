package Le.wedone.L15Sorting;
//import Le.wedone.L14Arrays.Arrays;
import java.util.Arrays;
import java.util.Collections;


public class Inbulit {
    public static void main(String[] args) {
        Integer arr[]   = {6,9,5,3,4,8,9,1,5,4};  // big integer
        // int arr[]   = {6,9,5,3,4,8};

       // Arrays.sort(arr);         having  O(n²) complexity
       Arrays.sort(arr,0,3);    // having O(n log n )  // only for accending order

       Arrays.sort(arr,3, arr.length,Collections.reverseOrder());

         for (int i = 0 ; i <arr.length ; i++){
             System.out.print (arr[i]+" ");
         }
    }
}
