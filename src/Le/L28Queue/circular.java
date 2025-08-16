package Le.L28Queue;

public class circular {

    static class queue{

        static  int size ;
        static int arr[] ;
        static int rear ;

        queue(int n){
            arr = new int[n];
            size = n ;
            rear = - 1 ;
        }

        public static boolean isempty(){

            return rear == -1 ;
        }

        public static void add(int data){
            if (rear == -1 ){
                System.out.println("queue is full");
                return;
            }
            size++;
            arr[rear] = data ;

        }


    }

    public static void main(String[] args) {

    }
}
