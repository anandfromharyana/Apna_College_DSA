package Practice.Lab;

import java.util.Scanner;

class DoublyLinkedListNode {
    int data;
    DoublyLinkedListNode prev;
    DoublyLinkedListNode next;

    DoublyLinkedListNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}

public class Doublelinkedlist {
    public static DoublyLinkedListNode insertNodeInSortedOrder(DoublyLinkedListNode head, int data) {
        DoublyLinkedListNode newNode = new DoublyLinkedListNode(data);

        if (head == null) {
            return newNode;
        }

         if (data < head.data) {
            newNode.next = head;
            head.prev = newNode;
            return newNode;
        }

        DoublyLinkedListNode current = head;

        while (current.next != null && current.next.data < data) {
            current = current.next;
        }

        newNode.next = current.next;
        if (current.next != null) {
            current.next.prev = newNode;
        }

        current.next = newNode;
        newNode.prev = current;

        return head;
    }

    public static void printDoublyLinkedList(DoublyLinkedListNode head) {
        DoublyLinkedListNode current = head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the number of elements in the doubly-linked list: ");
        int n = scanner.nextInt();

        DoublyLinkedListNode head = null;

        System.out.println("Enter the elements : ");
        for (int i = 0; i < n; i++) {
            int data = scanner.nextInt();
            head = insertNodeInSortedOrder(head, data);
        }

        System.out.println("Doubly-linked list after insertion :");
        printDoublyLinkedList(head);

        scanner.close();
    }
}

