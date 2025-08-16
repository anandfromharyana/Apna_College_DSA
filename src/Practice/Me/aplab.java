package Practice.Me;

import  java.util.*;

public class aplab {
    public static void main(String[] args) {
        int arr[] = new int[5] ;

        Scanner sc = new Scanner(System.in);
        for(int i = 0 ; i < arr.length ; i++ ){
            arr[i] = sc.nextInt() ;
        }

        int count = 0 ;
        for ( int i = 0 ; i < arr.length ; i++){
            int target = arr[4 - i] ;

            for(int j = 0 ; j < arr.length - i ; j++ ){

                if ( arr[j] >= target ){

                    int temp = target ;
                    target = arr[j] ;
                    arr[j] = temp ;

                    count = count + 1 ;

                }

            }

        }
            System.out.println( " no. of steps : " + count );

    }
}

