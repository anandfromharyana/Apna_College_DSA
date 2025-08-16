package Le.L21divideAndConquer;

public class rotatedArray {

    public static int search(int arr[],int tar,int si,int ei){
        if (si>ei){
            return -1 ;
        }

        int mid = si+(ei-si)/2 ;
        if (arr[mid] == tar){
            return mid ;
        }

        if (arr[si] <= arr[mid]){

            if (arr[si] <= tar && tar<=arr[mid]){
                return search(arr,tar,si,mid-1) ;
            }else {
                return search(arr,tar,mid+1,ei);
            }
        }
        else {
            if (arr[mid] <= tar && tar <= arr[ei]){
                return search(arr,tar,mid+1,ei);
            }else {
                return search(arr,tar,si,mid-1);
            }
        }

    }
  //  can be solved in the single itration using single for loop
    public static void main(String[] args) {
        int arr[] = {4,5,6,7,0,1,2};
        int tar = 0 ; // output expexted = 4
        System.out.println(search(arr,tar,0,arr.length-1));
        System.out.println(search(arr,5,0,arr.length-1));

    }
}
