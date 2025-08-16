package Le.L20Recursion;

public class sorted {
    public static boolean srt(int arr[] , int l){
        if (l == arr.length-1 ){
            return true ;
        }
        if (arr[l] > arr[l+1]){
            return false;
        }
        return srt(arr, l+1 ) ;
    }
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,8,9,13};
        System.out.println(srt(arr,0));
    }
}
