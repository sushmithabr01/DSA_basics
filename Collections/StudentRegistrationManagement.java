
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentRegistrationManagement {

    static LinkedHashMap<Integer, String> students = new LinkedHashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (students.containsKey(id)) {
            System.out.println("Student ID already registered!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        students.put(id, name);

        System.out.println("Student registered successfully!");
    }

    public static void removeStudent() {
        System.out.print("Enter Student ID to cancel registration: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (students.containsKey(id)) {
            students.remove(id);
            System.out.println("Registration cancelled successfully!");
        } else {
            System.out.println("Student ID not found!");
        }
    }

    public static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (students.containsKey(id)) {
            System.out.println("Student Found!");
            System.out.println("Student ID: " + id);
            System.out.println("Student Name: " + students.get(id));
        } else {
            System.out.println("Student not found!");
        }
    }

    public static void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("No student registrations available!");
            return;
        }

        System.out.println("\n===== STUDENT REGISTRATION LIST =====");
        System.out.printf("%-15s %-20s%n", "Student ID", "Student Name");
        System.out.println("------------------------------------");

        int position = 1;

        for (Map.Entry<Integer, String> entry : students.entrySet()) {
            System.out.printf("%-15d %-20s%n",
                    entry.getKey(), entry.getValue());

            position++;
        }
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== STUDENT REGISTRATION SYSTEM =====");
            System.out.println("1. Add Student Registration");
            System.out.println("2. Remove Cancelled Registration");
            System.out.println("3. Search Student");
            System.out.println("4. Display Registration Order");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;

                case 2:
                    removeStudent();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    displayStudents();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}
