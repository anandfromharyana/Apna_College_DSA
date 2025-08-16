package Le.L28Queue;

public class LLqueue {


    public static class Node{
        int data ;
        Node next ;
        Node prev ;

       public Node(int data ){
           this.data = data ;
           this.next = null ;
           this.prev = null ;
       }
    }
//    public static Node head ;
//    public static Node tail ;
//    public static int size ;
//
//    public void addf(int data){
//        Node temp = new Node(data);
//
//        if (head == null){
//            head = tail = temp ;
//        }
//
//        temp.next = head ;
//        head.prev = temp;
//        head = temp;
//
//        size++;
//    }

    static class queue{
        static Node head = null ;
        static Node tail = null ;

        public static boolean isempty(){
            return head==null & tail == null ;
        }

        public static void add(int data){
            Node newnpde = new Node(data);
            if (head == null){
                head = tail = newnpde ;
                return;
            }

            tail.next = newnpde;
            tail = newnpde ;

        }

        public static int remove(){
            if (isempty()){
                System.out.println("empty queue");
                return -1 ;
            }
            int front = head.data ;
            if (tail == head){
                tail = head = null;
            }else {
                head= head.next;
            }
            return front ;  // why not head.next;
        }
        public static int  peek(){
            if (isempty()){
                System.out.println("empty queue");
                return -1;
            }
            return head.data;
        }
    }

    public static void main(String[] args) {

        queue q = new queue();
        q.add(2) ;
        q.add(3) ;
        q.add(4) ;

        System.out.println((q).peek());
//        while (!q.isempty()){
//            System.out.println(q.peek());
//            q.remove();
//        }

    }
}
//
//LLqueue ll = new LLqueue();
//         ll.addf(1);
//         ll.addf(2);
//         ll.addf(3);
//
//
//         for (int x = size ; x>0 ;x-- ){
//        System.out.println(head.data); ;
//head= head.next ;
//         }