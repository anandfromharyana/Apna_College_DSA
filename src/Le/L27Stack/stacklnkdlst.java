package Le.L27Stack;

public class stacklnkdlst {

    static class  node{
        int data ;
        node next ;
        node(int data){
            this.data = data ;
            this.next = null ;
        }
    }

    public static class Stack{
        static node head = null ;

        public static boolean isempty(){
            return head==null ;
        }

        // push
        public static void push(int data){
            node newnode = new node(data);

            if (isempty()){
                head = newnode ;
            }

            newnode.next = head ;
            head = newnode ;
        }

        public static int pop(){
            if (isempty()){
                return -1 ;
            }
            int top = head.data ;
            head = head.next ;
            return top ;
        }

        //peek
        public static int peek(){
            if (isempty()){
                return -1 ;
            }

            return head.data ;

        }


    }

    public static void main(String[] args) {

//        stacklnkdlst lst = new stacklnkdlst();
        Stack lst = new Stack();
        lst.push(8) ;
        lst.push(4) ;
        lst.push(2) ;
        lst.push(0) ;

        while ( !lst.isempty()){
            System.out.println(lst.peek());
            lst.pop() ;
        }




    }
}
