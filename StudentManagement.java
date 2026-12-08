import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int studentId;
    private String name;
    private String department;
    private double marks;

    Student(int studentId, String name, String department, double marks) {
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }
    public String getName() {
        return name;
    }
    public String getDepartment() {
        return department;
    }
    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public void display() {
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
        System.out.println("------------------------");
    }
}

public class StudentManagement {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        if (searchIndex(id) != -1) {
            System.out.println("Student ID already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Marks: ");
        double marks = Double.parseDouble(sc.nextLine());

        if (marks < 0 || marks > 100) {
            System.out.println("Marks must be between 0 and 100.");
            return;
        }

        Student s = new Student(id, name, department, marks);
        students.add(s);

        System.out.println("Student added successfully!");
    }

    static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }
    static int searchIndex(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == id) {
                return i;
            }
        }
        return -1;
    }

    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = Integer.parseInt(sc.nextLine());

        int index = searchIndex(id);

        if (index != -1) {
            System.out.println("Student found:");
            students.get(index).display();
        } else {
            System.out.println("Student not found!");
        }
    }

    static void updateMarks() {
        System.out.print("Enter Student ID: ");
        int id = Integer.parseInt(sc.nextLine());

        int index = searchIndex(id);

        if (index != -1) {
            System.out.print("Enter New Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks!");
                return;
            }

            students.get(index).setMarks(marks);
            System.out.println("Marks updated successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    static void deleteStudent() {
        System.out.print("Enter Student ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        int index = searchIndex(id);

        if (index != -1) {
            students.remove(index);
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    static void displayAbove80() {
        boolean found = false;
        for (Student s : students) {
            if (s.getMarks() > 80) {
                s.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students scored above 80.");
        }
    }
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Display Students Above 80");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    displayStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateMarks();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    displayAbove80();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

