package Le.L21divideAndConquer;

public class quickkSort {

    public static void quicksortt(int arr[] , int si , int ei){
        if (si>= ei ){
            return;
        }
        int pindx = partition(arr,si,ei);
        quicksortt(arr,si,pindx-1);  // left part
        quicksortt(arr,pindx+1,ei); // right part

    }
    public static int partition(int arr[] , int si , int ei){
        int pivot = arr[ei] ;
        int i = si-1 ; // to make the place for the elements smaller than the pivot

        for (int j=si; j<ei; j++){
            if(arr[j] <= pivot){
                i++;
                int temp = arr[j] ;
                arr[j] = arr[i] ;
                arr[i] = temp ;
            }
        }

        i++;
        int temp = pivot;
        arr[ei] = arr[i] ;
        arr[i] = temp ;
        return i ;

    }

    public static void main(String[] args) {
        int arr[] = {1,8,1,9,1,8,6,3} ;
        quicksortt(arr,0,arr.length-1);

        for (int i = 0 ; i <arr.length ; i++){
            System.out.print(arr[i]+" ");
        }
    }
}
  