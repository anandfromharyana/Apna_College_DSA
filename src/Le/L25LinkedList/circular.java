package Le.L25LinkedList;


public class circular {

    public static Node head ;
    public static Node tail ;
    public static int  size ;

    class Node{
        int data ;
        Node next ;
        Node prev ;

        public Node(int data){
            this.data = data ;
            this.next = null ;
            this.prev = null ;
        }

    }

    public void addL(int data){

        Node newnode = new Node(data);

        if (head == null && tail == null){
            head = tail = newnode ;
            newnode.next = head;

        }else {

            newnode.prev = tail ;
            tail.next = newnode;
            tail = newnode ;
            newnode.next = head;
            head.prev = newnode ;

        }

    }

    public void print (){
        Node temp = head ;

        do {
            System.out.print(temp.data+ "<->");
            temp = temp.next ;
        }while (temp != head);
        System.out.println("null");
    }




    public static void main(String[] args) {

        circular cc = new circular();

        cc.addL(1);
        cc.addL(2);
        cc.addL(3);
        cc.addL(4);
        cc.addL(5);
        cc.addL(6);

        cc.print();
        System.out.println(head.prev.data + " " + "6");
        System.out.println(tail.prev.data + " " + "5");
        System.out.println(head.next.data + " " + "2");
        System.out.println(tail.next.data + " " + "1");

    }
}
