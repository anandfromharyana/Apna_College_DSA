package Le.L27Stack;

import java.util.Stack;

public class historgram {

    public static void  maxhigh(int [] arr){
        int maxarea = 0 ;
        int nsr[] = new int[arr.length];
        int nsl[] = new int[arr.length];

        // next smaller right
        Stack<Integer> s = new Stack<>();

        for (int i = arr.length-1  ; i >= 0 ; i--){
            while ( !s.empty() && arr[s.peek()] >= arr[i]){
                s.pop();
            }

            if (s.isEmpty()){
                nsr [i] = arr.length;
            }else {
                nsr[i] = s.peek();
            }
            s.push(i);
        }


        // next smaller left
          s = new Stack<>();

        for (int i = 0 ; i<arr.length ; i++){
            while ( !s.empty() && arr[s.peek()] >= arr[i]){
                s.pop();
            }

            if (s.isEmpty()){
                nsl [i] = -1;
            }else {
                nsl[i] = s.peek();
            }
            s.push(i);
        }

        // current area  : width = j-i-1 ;   // nsr[i] - nsl [j] - 1

        for (int i = 0 ; i < arr.length ; i++){
            int height = arr[i] ;
            int width = nsr[i] - nsl[i] -1 ;
            int currentarea = height * width ;

            maxarea = Math.max(currentarea,maxarea);
        }
        System.out.println(maxarea);

    }

    public static void main(String[] args) {
        int heihgts[] = {2,1,5,6,2,3};
        maxhigh(heihgts);


    }
}
