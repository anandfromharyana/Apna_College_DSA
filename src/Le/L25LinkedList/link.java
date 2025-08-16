package Le.L25LinkedList;



public class link {

    static void prtlinklst(node head){

        node curr = head ;
        while (curr!= null){
            System.out.println(curr.data);
            curr = curr.next ;
        }
    }

    public static void main(String[] args) {
        node p1 = new node(10);
        node p2 = new node(20);
        node p3 = new node(30);
        node p4 = new node(40);

        p1.next = p2 ;
        p2.next = p3 ;
        p3.next = p4;
        node head = p1 ;

        prtlinklst(head);

//        LinkedList<String> ss = new LinkedList<>();
//        ss.add("4");

    }



}

class node {
    int data ;
    node next;

    node(int data){
        this.data = data ;
        this.next = null;

    }
}