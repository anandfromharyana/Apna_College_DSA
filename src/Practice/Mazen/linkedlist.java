package Practice.Mazen;
class SinglyLinkedListNode {
    int data;
    SinglyLinkedListNode next;

        public SinglyLinkedListNode(int data) {
            this.data = data;
        }
    }

        public class linkedlist {
            static void printLinkedList(SinglyLinkedListNode head) {
                SinglyLinkedListNode current = head;

                while (current != null) {
                    System.out.println(current.data);
                    current = current.next;
                }
            }

            public static void main(String[] args) {

                SinglyLinkedListNode head = new SinglyLinkedListNode(1);
                head.next = new SinglyLinkedListNode(2);
                head.next.next = new SinglyLinkedListNode(3);

                 printLinkedList(head);
            }
        }




