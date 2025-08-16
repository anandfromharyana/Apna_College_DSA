package As.A20recursion;

public class OccurenceInArray {
    public static void occur(int arr[] , int key , int i){
        if (arr[i] == key){
            System.out.print(i);
        }
        if (i==arr.length-1){
            return;
        }
        occur(arr,key,i+1);
    }

    public static void main(String[] args) {
        int arr[]={3, 2, 4, 5,2,2,2,2,2, 6, 2, 7, 2, 2};

        occur(arr,2,0);

    }
}
