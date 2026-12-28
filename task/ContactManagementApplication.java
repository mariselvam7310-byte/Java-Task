
import java.util.ArrayList; 
import java.util.Scanner;

public class ContactManagementApplication { public static void main(String[] args) { Scanner sc
= new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<String> contacts = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            contacts.add(sc.nextLine());
        }

        String search = sc.nextLine();
        String oldName = sc.nextLine();
        String newName = sc.nextLine();
        String delete = sc.nextLine();

        if (contacts.contains(search)) {
            System.out.println("Contact Found: " + search);
        } else {
            System.out.println("Contact Not Found: " + search);
        }

        int updateIndex = contacts.indexOf(oldName);

        if (updateIndex != -1) {
            contacts.set(updateIndex, newName);
            System.out.println("Contact Updated Successfully");
        }

        if (contacts.remove(delete)) {
            System.out.println("Contact Deleted Successfully");
        }

        System.out.println("Final Contacts: " + contacts);

        sc.close();
    }

}