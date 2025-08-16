package Le.L25LinkedList.lk;

public class LinkedList {
    public  static class Node{
        int data ;  // data can be any types
        Node next ;
           public Node(int data){
              this.data = data ;
              this.next = null ;
          }
    }

    // head  , tail and size
    public static Node head ;
    public static Node tail ;
    public static int  size ;


    // adding the data at first
    public void addf(int data){
        Node newnode = new Node(data);
        size++;
        if (head == null){
            head = tail = newnode ;
            return;
        }
        newnode.next = head ;
        head = newnode ;
    }

    // adding the at the last
    public void addl(int data){
        Node newnode = new Node(data);
        size++;
        if (head == null){
            head = tail = newnode ;
            return;
        }
        tail.next = newnode ;
        tail = newnode ;
    }

    // adding at the index

    public void addm(int indx , int data){

        if (indx == 0 ){
            addf(data);
            return;
        }

         Node newnode = new Node(data) ;
         Node temp = head ;
         int i = 0 ;

         while (i<indx-1){
             temp = temp.next ;
             i++;
         }
         newnode.next = temp.next ;
         temp.next = newnode ;
    }

    // printing the linked list
    public void print(){
        Node temp = head ;
        while (temp != null){
            System.out.print(temp.data+" > ");
            temp = temp.next;
        }
        System.out.print("Null");
        System.out.println();
    }


    // removing from the linked list at first

    public int removefirst(){

        if (size==0){
            System.out.println("linked list is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            size = 0 ;
            int val = head.data;
            head = tail = null ;
            return val ;

        }

        size--;
        int val = head.data ;
        head = head.next ;
        return val ;
    }

    // removing from the last of the linked list

    public int removelast(){
        if (size == 0){
            System.out.println("Linked list is empty");
            return Integer.MIN_VALUE;
        } else if (size == 1) {
            int val = head.data ;
            head = tail = null ;
            size = 0 ;
            return  val ;

        }
        Node prev = head ;
        for (int i = 0 ; i < size-2 ; i++){
            prev = prev.next ;
        }
        int val = prev.next.data ;
        prev.next = null ;
        tail = prev ;
        size --;
        return val ;

    }

    // removing the nth node from the last

    public  void deletefromthenth(int n){
        int sz = 0 ;
        Node temp = head;

        while (temp != null ){
            temp = temp.next;
            sz++;
        }

        if (n==sz){
            head = head.next;
            return;
        }

        // sz-n
        int i = 1 ;
        int indxTOfind = sz-n;

        Node prev = head;
        while (i < indxTOfind){
            prev = prev.next ;
            i++;
        }
        prev.next = prev.next.next;
        return;

    }

    // ittative search
    public int itrsearch(int key){
        Node temp = head ;
        int i = 0 ;

        while (temp!= null){

            if (temp.data == key ){
                return i;

            }
            temp = temp.next ;
            i++;
        }

        return -1;
    }

    // recursive search for the linked list


    public int helper(Node head , int key){

        if (head == null) {
            return -1;
        }
        if (head.data == key){
            return 0;
        }

        int indx = helper(head.next,key);

        if (indx == -1){
            return  -1 ;
        }
        return indx+1;
     }

    public int recursivesrch(int key){
        return helper(head,key) ;
    }


    // reverse function

    public  void reverse(){
        Node prev = null;
        Node curr = tail = head ; // no need of tail
        Node nxt ;

        while (curr != null){
//            nxt = curr.next = prev =

            nxt = curr.next;
            curr.next = prev ;
            prev = curr ;
            curr = nxt;
        }
        head = prev;

    }

    // slow pointer and fast pointer
    // find mid node
    public Node findmid(Node head){
        Node slow = head ;
        Node fast = head ;
        while (fast != null && fast.next !=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }


    /// check palindrome
    public boolean ckecpalidrom() {
        if (head == null || head.next == null) {
            return true;
        }

        // find mid node
        Node midNode =(head);

        Node prev = null;
        Node curr = midNode;
        Node next;

        // reverse 2nd half
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        Node right = prev;
        Node left = head;
        // right half head

        while (right != null) {
            if (left.data != right.data) {
                return false;
            }
            left = left.next;
            right = right.next;

        }
        return true;
    }

    // Floyd's Cycles Finding Algorithm : to detect the loop or cycle in the linked list

    public static boolean iscycle(){
        Node slow = head ;
        Node fast = head ;

//        while (fast.next != null && fast != null ){
            while (fast != null && fast.next!= null ){

                slow = slow.next ;
            fast = fast.next.next ;

            if (slow == fast){
                return true ;
            }

        }

        return false ;
    }

    public static void removeCyle(){
        // detect cycle
        Node slow = head ;
        Node fast = head ;

        boolean cycle = false ;
         while (fast != null && fast.next!= null ){

            slow = slow.next ;
            fast = fast.next.next ;

            if (slow == fast){
                cycle = true ;

                break;
            }
        }

         if (cycle == false ){
             return;
         }
         // find meeting point

        slow = head ;
         Node prev = null ;
         while (slow != fast){
             prev = fast ;
             slow = slow.next ;
             fast = fast.next ;

         }
         prev.next = null ;


    }







    private  Node getMid(Node head ){
        Node slow = head ;
        Node fast = head.next;

        while (fast != null && fast.next != null){
            slow = slow.next ;
            fast = fast.next.next;

        }
        return slow;

    }

    private  Node merge(Node left , Node right){
        Node mergedLL = new Node(-1);
        Node temp = mergedLL ;

        while (left != null && right != null){ //

            if (left.data <= right.data){
                temp.next = left ;
                left = left.next ;
                temp = temp.next ;
            }else {
                temp.next = right;
                right = right.next;
                temp = temp.next ;

            }
        }

        while (left != null){
            temp.next = left ;
            left = left.next ;
            temp = temp.next ;
        }

        while (right != null){
            temp.next = right ;
            right = right.next;
            temp = temp.next ;
        }

        return mergedLL.next ;

    }

    public Node mergesort(Node head){

        if (head == null || head.next == null){
            return head ;
        }

        // to find mid
        Node mid = getMid(head);

        // find left half and right half
        Node righthead = mid.next;
        mid.next = null ;
        Node newleft = mergesort(head);
        Node newright = mergesort(righthead);

        // merge
        return merge(newleft,newright);

    }

    // find mid
    // reverse 2nd
    // alt merge



    public void zigzag(){

        Node left = head ;
//        print();
        reverse(); // it will reverse the linked list
//        System.out.println();
        Node right = head ;
//        print();
//        System.out.println();


        Node temp = left ;


        for (int i = 1 ; i <= size ; i++ ){
//            System.out.println(i);

            if (i % 2 == 1 ){
                temp.next = left ;
                left = left.next ;
                temp = temp.next ;
            }else {
                temp.next = right ;
                right = right.next;
                temp = temp.next ;
            }

            if (i == size){
                temp.next = null ;
            }


        }


        head = temp ;
        print();

    }


//    public void zigzag(){
//        Node slow = head ;
//        Node fast = head.next ;
//
//        while (fast != null && fast.next != null){
//            slow = slow.next;
//            fast = fast.next.next ;
//        }
//        Node mid = slow ;
//
//        Node curr = mid.next ;
//        mid.next = null ;
//        Node prev = null ;
//        Node next ;
//
//        while ((curr != null)){
//            next = curr.next;
//            curr.next = prev ;
//            prev = curr ;
//            curr = next ;
//
//        }
//
//        Node left = head ;
//        Node right = prev ;
//        Node nextl , nextr ;
//
//        while (left != null && right != null ){
//            nextl = left.next ;
//            left.next = right ;
//            nextr = right.next ;
//            right.next = nextl ;
//
//            left = nextl ;
//            right = nextr;
//        }
//
//    }
//
//






    public static void main(String[] args) {

        LinkedList lk = new LinkedList() ;

        
        head = new Node(1);
//        head.next = new Node(2);
//        Node temp = new Node(3);
//
//
//        head.next.next= temp;
//        head.next.next.next= new Node(3 );
//        head.next.next.next.next= new Node(4 );
//        head.next.next.next.next.next= temp;
//        System.out.println(head);
//
//        System.out.println(iscycle());
//        removeCyle();
//        System.out.println(iscycle());


        lk.addf(1);
        lk.addl(2);
        lk.addl(3);
        lk.addl(4);
        lk.addl(5);
        lk.addl(6);


        lk.print();

        System.out.println(head);
        System.out.println(head.next);
        System.out.println(head.next.next);
        System.out.println(head.next.next.next);
        System.out.println(head.next.next.next.next);
        System.out.println(head.next.next.next.next.next);


//        System.out.println();
//        lk.zigzag();
//        lk.print();

//        lk.addl(1);
//        lk.addl(0);
//        lk.addl(0);
//        lk.addm(3,2);
////        System.out.println(size);
//        lk.print();
//        lk.head = lk.mergesort(lk.head);
//        System.out.println();
//        lk.print();

//
//        System.out.println();
//
//         System.out.println(lk.ckecpalidrom());
//        System.out.println(tail);
//        System.out.println(head);
//
//
//        System.out.println();
//        System.out.println();
//        System.out.println();
//
//        int x = lk.itrsearch(5);
//        int y = lk.itrsearch(10);
//        System.out.println("itrative serarch : "+ x );
//        System.out.println("itrative serarch : "+ y );
//
//        int z = lk.recursivesrch(6);
//        System.out.println(z);
//        System.out.println();
//        System.out.println()

//        lk.reverse();
//        lk.print();
//        System.out.println();
//
//        lk.reverse();
//        lk.deletefromthenth(3);
//        lk.print();
//        System.out.println();

//        int a = 2 ;
//        int b = 3 ;
//        int c = 5 ;
//
//        a = c = a ;
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(c);

//        lk.removefirst();
//        System.out.println(size);
//        lk.print();
//        System.out.println();
//        System.out.println();
//        lk.removelast();
//        System.out.println(size);
//        lk.print();
    }
}

























//
//
//
//public void zigzag(){
//    Node left = head ;
//    reverse();
//    Node right = head ;
//
//    Node dummy  = new Node(-1) ;
//    Node temp = dummy ;
//
//
//
//    for (int i = 1 ; i <= size ; i++){
//        if (i % 2 == 1 ){
//            temp.next = left.next ;
////                temp = temp.next ;
////                left = left.next ;
////            }else if (i % 2 == 0) {
////                temp.next = right.next ;
////                temp = temp.next ;
//////                right = right.next ;
//        }
//        if (i==size){
//            temp.next = null ;
//            return;
//        }
//    }
//
//    head = dummy ;
//
//}
