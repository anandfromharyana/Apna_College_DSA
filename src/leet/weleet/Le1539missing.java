package leet.weleet;

import java.util.HashSet;

public class Le1539missing {

    public static int findKthPositive(int[] arr, int k) {

        HashSet<Integer> hs = new HashSet<>();
        for (int i = 0 ; i < arr.length ; i++ ){


            hs.add(arr[i]);
        }


        int x = 0 ;
        for (int i = 0 ; i <= arr.length+k ; i++){
            if ( !hs.contains(i)   ){
                if (x == k ){
                    return i ;
                }
                x++;
            }
        }

        return x ;
    }

    public static void main(String[] args) {
        int arr[] = {2,3,4,7,11} , k = 5 ;
        System.out.println(findKthPositive(arr,k));
    }
}
