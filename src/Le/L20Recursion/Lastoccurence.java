package Le.L20Recursion;

public class Lastoccurence {

    public static int lastocc(int arr[] , int key , int i ){

        if (i == arr.length ){
            return -1 ;
        }

        int occur = lastocc(arr , key , i +1) ;
        if (arr[i] == key  &&  occur == -1){
            return i ;
        }

        return occur;
    }

    public static void main(String[] args) {
       int arr[] = {1,6,4,8,6,8} ;
        System.out.println(lastocc(arr , 8 , 0) );

    }
}
