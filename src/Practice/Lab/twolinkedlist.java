package Practice.Lab;
import java.util.Scanner;

    class ListNode {
        int data;
        ListNode next;

        ListNode(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public class twolinkedlist {
        public static int compareLinkedLists(ListNode head1, ListNode head2) {
            while (head1 != null && head2 != null) {
                if (head1.data != head2.data) {
                    return 0;
                }
                head1 = head1.next;
                head2 = head2.next;
            }

             if (head1 == null && head2 == null) {
                return 1;
            } else {
                return 0;
            }
        }

        public static ListNode createLinkedList() {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter the number of elements in the linked list = ");
            int n = scanner.nextInt();
            ListNode dummy = new ListNode(0);
            ListNode current = dummy;

            System.out.println("Enter the elements of the linked list :- ");
            for (int i = 0; i < n; i++) {
                int data = scanner.nextInt();
                current.next = new ListNode(data);
                current = current.next;
            }

            return dummy.next;
        }

        public static void main(String[] args) {
            System.out.println("Enter elements for the first linked list.");
            ListNode list1 = createLinkedList();

            System.out.println("Enter elements for the second linked list.");
            ListNode list2 = createLinkedList();

             int result = compareLinkedLists(list1, list2);

            if (result == 1) {
                System.out.println("The linked lists are equal.");
            } else {
                System.out.println("The linked lists are not equal.");
            }
        }
    }
