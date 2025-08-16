package Le.L27Stack;

import java.util.Stack;

public class reverse {

    public static  void bottompush(Stack<Integer> st , int data){

        if ( st.isEmpty()){
            st.push(data) ;
            return;
        }

        int y = st.pop() ;
        bottompush(st, data); ;
        st.push(y);
    }

    public static void reversestack(Stack<Integer> st ){
        if (st.empty()){
            return;
        }

        int x = st.pop();
        reversestack(st);
        bottompush(st,x);

    }

//    public static Stack<Integer> reversestack(Stack<Integer> stk ){
//
//        Stack<Integer> temp = new Stack<>();
//
//        while (!stk.empty()){
//             temp.push(stk.peek());
//             stk.pop();
//        }
//        return temp ;
//
//    }

    public static void prinstk(Stack<Integer> stk ){
        while (!stk.empty()){
            System.out.println(stk.peek());
            stk.pop();
        }
    }

    public static void main(String[] args) {
        Stack<Integer> stk = new Stack<>();
        stk.push(1);
        stk.push(2);
        stk.push(3);

//        prinstk(stk);
         reversestack(stk) ;
        System.out.println("reverse");
        prinstk(stk);

    }
}
