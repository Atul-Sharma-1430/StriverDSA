package LinkedList.HardProblemOfLL;

import java.util.Scanner;

public class CycleInLL {

    public static int findLengthOfLoop(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            // Agar dono pointers mil gaye toh cycle exist karti hai
            if (slow == fast) {

                // Slow ko wapas head par le aayenge
                slow = head;

                // Cycle ka starting node find karenge
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                // Cycle ki length count karenge
                int len = 1;
                fast = fast.next;

                while (fast != slow) {
                    len++;
                    fast = fast.next;
                }

                return len;
            }
        }

        // Agar cycle nahi hai toh 0 return karenge
        return 0;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Cycle Length: 0");
            sc.close();
            return;
        }

        Node head = null;
        Node temp = null;

        System.out.println("Enter node values:");

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();

            Node newNode = new Node(val);

            if (head == null) {
                head = newNode;
                temp = newNode;
            } else {
                temp.next = newNode;
                temp = temp.next;
            }
        }

        System.out.print("Enter cycle position (-1 for no cycle): ");
        int pos = sc.nextInt();

        if (pos >= 0 && pos < n) {
            temp = head;

            Node cycleNode = head;

            for (int i = 0; i < n - 1; i++) {
                temp = temp.next;
            }

            for (int i = 0; i < pos; i++) {
                cycleNode = cycleNode.next;
            }

            temp.next = cycleNode;
        }

        System.out.println("Cycle Length: " + findLengthOfLoop(head));

        sc.close();
    }
}