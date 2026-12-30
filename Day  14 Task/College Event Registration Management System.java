
import java.util.Scanner;

class Node {
    int id;
    Node next;

    Node(int id) {
        this.id = id;
        next = null;
    }
}

public class  Main {

    static Node head = null;

    // Insert at beginning
    static void insertFirst(int id) {
        Node newNode = new Node(id);
        newNode.next = head;
        head = newNode;
        System.out.println("Registration successful");
    }

    // Insert at end
    static void insertLast(int id) {
        Node newNode = new Node(id);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Registration successful");
    }

    // Delete registration
    static void delete(int id) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.id == id) {
            head = head.next;
            System.out.println("Registration cancelled");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Registration ID not found");
        } else {
            temp.next = temp.next.next;
            System.out.println("Registration cancelled");
        }
    }

    // Search registration
    static void search(int id) {
        Node temp = head;

        while (temp != null) {
            if (temp.id == id) {
                System.out.println("Registration ID found");
                return;
            }
            temp = temp.next;
        }

        System.out.println("Registration ID not found");
    }

    // Display registrations
    static void display() {
        if (head == null) {
            System.out.println("No registrations");
            return;
        }

        Node temp = head;

        System.out.print("Registrations: ");

        while (temp != null) {
            System.out.print(temp.id + " ");
            temp = temp.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Insert Beginning");
            System.out.println("2. Insert End");
            System.out.println("3. Delete");
            System.out.println("4. Search");
            System.out.println("5. Display");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.print("Enter ID: ");
                    insertFirst(sc.nextInt());
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    insertLast(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    delete(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    search(sc.nextInt());
                    break;

                case 5:
                    display();
                    break;

                case 6:
                    System.out.println("Thank you");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
