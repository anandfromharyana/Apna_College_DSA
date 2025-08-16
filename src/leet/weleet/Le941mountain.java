package leet.weleet;

public class Le941mountain {
    public static boolean validMountainArray(int[] arr) {
        if(arr.length<3){
            return false ;
        }

        int mountain = 0 ;
        int peak = 0 ;

        for(int i = 0 ; i < arr.length ; i++ ){
            if (mountain < arr[i]){
                mountain = arr[i];
                peak = i ;

            }

        }
        if(peak == arr.length-1 || peak == 0){
            return false;
        }

        for (int i = 0 ; i < peak ; i++){

            if (arr[i] > arr[i+1]){
                return false;
            }
        }


        for (int i = peak ; i < arr.length-1 ;i++ ){

            if (arr[i] < arr[i+1]){
                return false;
            }

        }

        return true ;

    }

    public static void main(String[] args) {
        int arr[] = {0,1,2,3,4,5,6,7,8,9};
        System.out.println(validMountainArray(arr));
    }
}
