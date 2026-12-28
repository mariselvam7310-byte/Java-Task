import java.util.Scanner;

class Student { private int rollNumber; private String name; private int
marks;

    void setDetails(int rollNumber, String name, int marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        setMarks(marks);
    }

    void setMarks(int marks) {
        if (marks >= 0 && marks <= 100) {
            this.marks = marks;
        }
    }

    int getMarks() {
        return marks;
    }

    String calculateGrade() {
        if (marks >= 90) {
            return "A";
        } else if (marks >= 75) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else {
            return "Fail";
        }
    }

    void display() {
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Student Name: " + name);
        System.out.println("Marks: " + getMarks());
        System.out.println("Grade: " + calculateGrade());
    }

}

public class StudentResultManagement { public static void main(String[] args) { Scanner sc
= new Scanner(System.in);

        int roll = sc.nextInt();
        sc.nextLine();

        String name = sc.nextLine();
        int marks = sc.nextInt();

        Student s = new Student();

        s.setDetails(roll, name, marks);
        s.display();

        sc.close();
    }

}
