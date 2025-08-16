package Le.L27Stack;

import java.util.*;

public class pushbottom {

    public static  void bpush(Stack<Integer> st , int data){

        if ( st.isEmpty()){
           st.push(data) ;
           return;
        }

        int y = st.pop() ;
        bpush(st, data) ;
        st.push(y);
    }

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);

//        while (!st.empty()){
//            System.out.print(st.peek() +" ");
//            st.pop();
//        }

        System.out.println();
        bpush(st,9);

        while (!st.empty()){
            System.out.print(st.peek()+" ");
            st.pop();
        }

    }
}
