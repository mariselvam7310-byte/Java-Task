
import java.util.Scanner;

class HomeLoan {

    private String name;
    private int age;
    private double salary;
    private int cibil;
    private double loanAmount;

    
      HomeLoan  (String name, int age,
            double salary, int cibil, double loanAmount) {

        this.name = name;
        this.age = age;
        this.salary = salary;
        this.cibil = cibil;
        this.loanAmount = loanAmount;
    }

    
    public String getName() {
        return name;
    }

    public void checkLoan() {

        boolean approved = true;
        int count = 0;

        System.out.println("\n===== LOAN RESULT =====");

        if (age < 21 || age > 60) {
            approved = false;
            count++;
        }

        if (salary < 20000) {
            approved = false;
            count++;
        }

        if (cibil < 700) {
            approved = false;
            count++;
        }

        if (loanAmount > salary * 60) {
            approved = false;
            count++;
        }

        if (approved) {
            System.out.println("HOME LOAN: APPROVED");
            System.out.println("Reason: All eligibility conditions are satisfied.");
        }
        else {

            System.out.println("HOME LOAN: NOT APPROVED");
            System.out.println("\nReasons:");

            int reason = 1;

            for (int i = 1; i <= 4; i++) {

                switch (i) {

                    case 1:
                        if (age < 21 || age > 60) {
                            System.out.println(reason++ +
                                ". Age is not eligible.");
                        }
                        break;

                    case 2:
                        if (salary < 20000) {
                            System.out.println(reason++ +
                                ". Monthly salary is too low.");
                        }
                        break;

                    case 3:
                        if (cibil < 700) {
                            System.out.println(reason++ +
                                ". CIBIL score is below 700.");
                        }
                        break;

                    case 4:
                        if (loanAmount > salary * 60) {
                            System.out.println(reason++ +
                                ". Loan amount exceeds the eligible limit.");
                        }
                        break;
                }
            }
        }
    }
}

public class Home
 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HomeLoan h = new HomeLoan();

        System.out.println("===== HOME LOAN SYSTEM =====");

        System.out.print("\nEnter Customer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Monthly Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter CIBIL Score: ");
        int cibil = sc.nextInt();

        System.out.print("Enter Loan Amount: ");
        double loanAmount = sc.nextDouble();

        h.setDetails(name, age, salary, cibil, loanAmount);

        System.out.println("\n===== LOAN DETAILS =====");

        System.out.println("Customer Name: " + h.getName());
        System.out.println("Age: " + age);
        System.out.println("Monthly Salary: " + salary);
        System.out.println("CIBIL Score: " + cibil);
        System.out.println("Loan Amount: " + loanAmount);

        h.checkLoan();

        sc.close();
    }
}
