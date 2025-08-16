package Le.L25LinkedList;

public   class Doubley {
    public static Node head ;
    public static Node tail ;
    public static int size ;

    public class Node{
        int data ;
        Node prev ;
        Node next ;

        public Node(int data){
            this.data = data ;
            this.next = null ;
            this.prev = null ;

        }
    }

    public void  addfirst(int data ){
        Node newnode = new Node(data) ;
        size++;
        if (head == null){
            head = tail = newnode ;
            return;
        }

        newnode.next = head ;
        head.prev = newnode ;
        head = newnode ;

    }

    public void addlast(int data){
        Node newnode = new Node(data);
        size++;

        if (head == null){
            head = tail = newnode ;
            return;
        }
        tail.next = newnode ;
        newnode.prev = tail;
        tail = newnode ;


    }

    public int removefirst(){
        if (head == null){
            System.out.println("Doubley linked list is empty ");
            return Integer.MIN_VALUE;
        }

        if (size == 1){
            int val = head.data ;
            head = tail = null ;
            size--;
            return val ;
        }


        int val = head.data ;
        head = head.next ;
        head.prev = null ;
        size--;
        return val;
    }

    public int removelast(){
        if (size == 0){
            System.out.println("List is empty");
            return Integer.MIN_VALUE;
        } else if (size ==1 ) {
            int val = tail.data ;
            head = tail = null ;
            size = 0 ;
            return  val ;
        }

        int val = tail.data ;
        tail = tail.prev ;
        tail.next = null ;
        size--;
        return val;

    }

    public void reverse(){
        Node curr = head ;
        Node prev = null ;
        Node next ;

        while (curr!=null){
            next = curr.next ;
            curr.next = prev ;
            curr.prev = next ;

            prev = curr ;
            curr = next ;
        }

        head = prev ;

    }


    public void print(){
        Node temp = head ;

        System.out.print("null<->");
        while (temp!= null){
            System.out.print(temp.data+"<->");
            temp = temp.next;
        }
        System.out.println("null");
    }


    public static void main(String[] args) {

        Doubley dl = new Doubley();
        dl.addfirst(2);
        dl.addfirst(1);
        dl.addfirst(4);
        dl.addfirst(2);
        dl.addfirst(4);
        dl.addfirst(2);
        dl.print();
        dl.addlast(33);
        dl.print();

        System.out.println(head.data);
        System.out.println(head.next.data);
        System.out.println(head.next.next.data);
        System.out.println(head.next.next.next.data);
        System.out.println(head.next.next.next.next.data);
        System.out.println(head.next.next.next.next.next.data);
//        dl.removelast();
//
//        dl.reverse();
//        dl.print();


//        System.out.println(tail.next.data); // should write the null value ??????

//        dl.removefirst();
//        dl.print();
//

    }

}
