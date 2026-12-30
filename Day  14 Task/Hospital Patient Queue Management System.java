
import java.util.Scanner;

class Node
{
    int patientID;
    Node next;

    Node(int id)
    {
        patientID = id;
        next = null;
    }
}

class HospitalQueue
{
    Node head = null;

    // Emergency Registration - Insert at Beginning
    void insertBeginning(int id)
    {
        Node newNode = new Node(id);

        newNode.next = head;
        head = newNode;

        System.out.println("Emergency Patient Registered Successfully");
    }

    // Normal Registration - Insert at End
    void insertEnd(int id)
    {
        Node newNode = new Node(id);

        if (head == null)
        {
            head = newNode;
        }
        else
        {
            Node temp = head;

            while (temp.next != null)
            {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println("Patient Registered Successfully");
    }

    // Patient Discharge - Delete by ID
    void deletePatient(int id)
    {
        if (head == null)
        {
            System.out.println("No Patients Available");
            return;
        }

        if (head.patientID == id)
        {
            head = head.next;
            System.out.println("Patient Discharged Successfully");
            return;
        }

        Node temp = head;

        while (temp.next != null && temp.next.patientID != id)
        {
            temp = temp.next;
        }

        if (temp.next == null)
        {
            System.out.println("Patient Not Found");
        }
        else
        {
            temp.next = temp.next.next;
            System.out.println("Patient Discharged Successfully");
        }
    }

    // Search Patient
    void searchPatient(int id)
    {
        Node temp = head;
        int position = 1;

        while (temp != null)
        {
            if (temp.patientID == id)
            {
                System.out.println("Patient Found!");
                System.out.println("Patient ID: " + id);
                System.out.println("Queue Position: " + position);
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Patient Not Found");
    }

    // Display Patient Queue
    void displayQueue()
    {
        if (head == null)
        {
            System.out.println("No Patients Available");
            return;
        }

        Node temp = head;

        System.out.println("Current Patient Queue:");

        while (temp != null)
        {
            System.out.print(temp.patientID + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }
}

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        HospitalQueue h = new HospitalQueue();

        int choice, id;

        while (true)
        {
            System.out.println("\n1. Emergency Registration");
            System.out.println("2. Normal Registration");
            System.out.println("3. Patient Discharge");
            System.out.println("4. Search Patient");
            System.out.println("5. Display Queue");
            System.out.println("6. Exit");

            System.out.print("\nEnter Choice: ");
            choice = sc.nextInt();

            switch (choice)
            {
                case 1:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    h.insertBeginning(id);
                    break;

                case 2:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    h.insertEnd(id);
                    break;

                case 3:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    h.deletePatient(id);
                    break;

                case 4:
                    System.out.print("Enter Patient ID: ");
                    id = sc.nextInt();
                    h.searchPatient(id);
                    break;

                case 5:
                    h.displayQueue();
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
