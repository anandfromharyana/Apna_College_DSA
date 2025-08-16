package Practice.Lab;

import java.sql.SQLOutput;

//  compare two array and print elements that are present in the second array that are not present in the first.
//
//
//add element in a sorted array and count how many switches we have to do inorder to place in its place.
public class Arraycompare {

    public static void compare(int arr1[] , int arr2[]){

        for (int i = 0 ; i < arr1.length ; i++){
            int x = arr1[i] ;

            for (int j = 0 ; j < arr2.length ; j++){
                if (x == arr2[j]){
                    break;
                }

                if (j == arr2.length-1 && x != arr2[j] ){
                    System.out.print(x + " ");
                }
            }
        }
        System.out.println();

    }
    public static void main(String[] args) {
        int arr1[] = {7,2,5,1,3,4} ;
        int arr2[] = {7,2,5,6,9,3,4};

        System.out.print(" The Elements of array 1 that are not present in array 2 is : ");
        compare(arr1,arr2);
        System.out.print(" The Elements of array 2 that are not present in array 1 is : ");
        compare(arr2,arr1);
    }
}
