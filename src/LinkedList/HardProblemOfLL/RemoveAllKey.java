package LinkedList.HardProblemOfLL;

import java.util.Scanner;

public class RemoveAllKey {

    public static Node removeKey(Node head, int key) {

        Node dummy = new Node(-1);
        dummy.next = head;

        Node temp = dummy;

        while (temp.next != null) {

            if (temp.next.data == key) {
                temp.next = temp.next.next;
            } else {
                temp = temp.next;
            }
        }

        return dummy.next;
    }

    public static void printList(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        System.out.println("Enter linked list elements:");

        for (int i = 0; i < n; i++) {

            int data = sc.nextInt();
            Node newNode = new Node(data);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        System.out.print("Enter key to remove: ");
        int key = sc.nextInt();

        head = removeKey(head, key);

        System.out.println("Updated Linked List:");
        printList(head);

        sc.close();
    }
}