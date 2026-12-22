
import java.util.Scanner;


class Employee {
    String name;
    int experience;
    int performance;
    int leadership;
    int target;

    
    Employee(String name, int experience, int performance,
             int leadership, int target) {

        this.name = name;
        this.experience = experience;
        this.performance = performance;
        this.leadership = leadership;
        this.target = target;
    }

    void display() {
        System.out.println("\n===== EMPLOYEE DETAILS =====");
        System.out.println("Name: " + name);
        System.out.println("Experience: " + experience + " Years");
        System.out.println("Performance: " + performance);
        System.out.println("Leadership: " + leadership);
        System.out.println("Target Achievement: " + target + "%");
    }
}

class Promotion extends Employee {

    Promotion(String name, int experience, int performance,
              int leadership, int target) {

        super(name, experience, performance, leadership, target);
    }

    void checkPromotion() {
        int count = 0;

        if (experience >= 3) count++;
        if (performance >= 8) count++;
        if (leadership >= 7) count++;
        if (target >= 80) count++;

        System.out.println("\n===== PROMOTION RESULT =====");

        if (count >= 3) {
            System.out.println("Promotion: APPROVED");
            System.out.println("Reasons:");
            if (experience >= 3)
                System.out.println("1. Required work experience completed.");
            if (performance >= 8)
                System.out.println("2. Excellent work performance.");
            if (leadership >= 7)
                System.out.println("3. Good leadership skills.");
            if (target >= 80)
                System.out.println("4. Company targets achieved.");

            System.out.println("New Designation: Senior Employee");

        } else {
            System.out.println("Promotion: NOT APPROVED");
            System.out.println("Reasons:");

            if (experience < 3)
                System.out.println("1. Work experience is below 3 years.");
            if (performance < 8)
                System.out.println("2. Performance needs improvement.");
            if (leadership < 7)
                System.out.println("3. Leadership skills need improvement.");
            if (target < 80)
                System.out.println("4. Target achievement is below 80%.");
        }
    }
}


public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== EMPLOYEE PROMOTION SYSTEM =====");

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Experience: ");
        int experience = sc.nextInt();

        System.out.print("Enter Performance (1-10): ");
        int performance = sc.nextInt();

        System.out.print("Enter Leadership (1-10): ");
        int leadership = sc.nextInt();

        System.out.print("Enter Target Achievement (%): ");
        int target = sc.nextInt();

        Promotion p = new Promotion(name, experience,
                performance, leadership, target);

        p.display();
        p.checkPromotion();

        sc.close();
    }
}
