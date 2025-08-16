package Le.wedone.L14Arrays;

public class Prefix {
    // watch or do again





    public static void prefix(int pre[]){
        int sum = 0 ;
        for (int i = 0 ; i <= pre.length - 1  ; i++ ){

            sum = sum + pre[i] ;
            pre[i] = sum ;
        }
    }

    public static void main(String[] args) {
        int arr[] = {1,2,3,4,5} ;
        prefix(arr);
        for (int i = 0 ; i <= arr.length - 1; i++){
            System.out.println(arr[i]);
        }
    }
}
