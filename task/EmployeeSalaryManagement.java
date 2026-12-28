import java.util.Scanner;

class Employee { int id; String name; double basicSalary; double bonus;

    void acceptDetails(int id, String name,
                       double basicSalary, double bonus) {
        this.id = id;
        this.name = name;
        this.basicSalary = basicSalary;
        this.bonus = bonus;
    }

    double calculateSalary() {
        return basicSalary + bonus;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
    }

}

public class EmployeeSalaryManagement { public static void main(String[] args) { Scanner sc
= new Scanner(System.in);

        Employee e = new Employee();

        int id = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();

        double salary = sc.nextDouble();
        double bonus = sc.nextDouble();

        e.acceptDetails(id, name, salary, bonus);
        e.display();

        sc.close();
    }

}