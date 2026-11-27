
import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagement {

    ArrayList<Student> students = new ArrayList<>();
    Scanner input = new Scanner(System.in);

    public void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter Department: ");
        String department = input.nextLine();

        System.out.print("Enter Semester: ");
        int semester = input.nextInt();
        input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();

        Student s = new Student(id, name, department, semester, email);
        students.add(s);

        System.out.println("Student Added Successfully!");
    }

    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("===== ALL STUDENTS =====");

        for (Student s : students) {
            System.out.println("Student ID: " + s.getStudentId());
            System.out.println("Name: " + s.getName());
            System.out.println("Department: " + s.getDepartment());
            System.out.println("Semester: " + s.getSemester());
            System.out.println("Email: " + s.getEmail());
        }
    }

    public void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        int id = input.nextInt();

        for (Student s : students) {

            if (s.getStudentId() == id) {
                System.out.println("Student Found!");
                System.out.println("Name: " + s.getName());
                System.out.println("Department: " + s.getDepartment());
                System.out.println("Semester: " + s.getSemester());
                System.out.println("Email: " + s.getEmail());
                return;
            }
        }

        System.out.println("Student Not Found!");
    }public void deleteStudent() {

    System.out.print("Enter Student ID to delete: ");
    int id = input.nextInt();

    for (Student s : students) {

        if (s.getStudentId() == id) {

            students.remove(s);
            System.out.println("Student Deleted Successfully!");
            return;
        }
    }

    System.out.println("Student Not Found!");
}
}
