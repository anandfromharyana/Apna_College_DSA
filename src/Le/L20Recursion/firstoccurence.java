package Le.L20Recursion;

public class firstoccurence {

    public static int inde(int arr[] , int key , int i ){
        if (i == arr.length ){
            return -1;
        }

        if (arr[i] == key) {

            return i ;
        }

        return inde(arr , key , i+1) ;
    }

    public static void main(String[] args) {
        int arr[] = {2,6,5,9,7,3,7,5,4,8};
        System.out.println(inde(arr ,5 , 0) );

    }
}
