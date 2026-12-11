package LinkedList.MediumProblemOfDLL;

import java.util.Scanner;

class Node {
    int data;
    Node next;
    Node prev;

    Node(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

public class RemoveAllOccur {

    public static Node removeDuplicates(Node head) {

        Node curr = head;

        while (curr != null && curr.next != null) {

            while (curr.next != null && curr.data == curr.next.data) {

                curr.next = curr.next.next;

                if (curr.next != null) {
                    curr.next.prev = curr;
                }
            }

            curr = curr.next;
        }

        return head;
    }

    public static void printList(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data);

            if (temp.next != null) {
                System.out.print(" <-> ");
            }

            temp = temp.next;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        System.out.println("Enter sorted DLL elements:");

        for (int i = 0; i < n; i++) {

            int data = sc.nextInt();

            Node newNode = new Node(data);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        head = removeDuplicates(head);

        System.out.println("After removing duplicates:");
        printList(head);

        sc.close();
    }
}