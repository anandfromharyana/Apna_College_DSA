package Le.L27Stack;

import java.util.Stack;

public class nextgreater {

//    public static int[] nextgreat(int arr[]){
//
//
//    }

    public static void main(String[] args) {
        int arr[] = {6,8,0,1,3};
//        int temp[] = nextgreat(arr) ;
        Stack<Integer> s = new Stack<>();
        int nextgrtr [] = new int[arr.length];


        // O(N) time complexity
        for (int i=arr.length -1 ; i>=0 ; i--){
            // while
            while ( !s.empty() && arr[s.peek()] <= arr[i]){
                s.pop();
            }

            // if else

            if (s.empty()){
                nextgrtr[i] = -1 ;
            }else {
                nextgrtr[i]= arr[s.peek()];
            }
            // push in s
            s.push(i);
        }

        for (int i = 0 ; i < nextgrtr.length ; i++ ){
            System.out.print(nextgrtr[i]+" ");
        }
        System.out.println();

        // next greater right
        // next greater left
        // next smaller right
        // next smaller left


//        int tem = -1 ;
//        int max = 0 ;
//
//        for (int i = arr.length-1 ; i >= 0 ; i--){
//
//
//            if (arr[i-1] < arr[i]){
//                max = Math.max(arr[i-1] , arr[i-1]);
//
//            }
//        }


        
    }
}
