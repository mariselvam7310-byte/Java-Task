import java.util.ArrayList; import java.util.Scanner;

public class StudentAttendanceManagement { public static void main(String[] args) { Scanner sc
= new Scanner(System.in);

        int n = sc.nextInt();

        ArrayList<Integer> attendance = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            attendance.add(sc.nextInt());
        }

        int newStudent = sc.nextInt();
        int removeStudent = sc.nextInt();
        int searchStudent = sc.nextInt();

        attendance.add(newStudent);

        System.out.println("Student Added: " + newStudent);

        if (attendance.remove(Integer.valueOf(removeStudent))) {
            System.out.println("Student Removed: " + removeStudent);
        }

        if (attendance.contains(searchStudent)) {
            System.out.println("Student " + searchStudent
                    + " is Present");
        } else {
            System.out.println("Student " + searchStudent
                    + " is Absent");
        }

        System.out.println("Final Attendance: " + attendance);

        sc.close();
    }

}