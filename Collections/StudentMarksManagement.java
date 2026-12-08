import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StudentMarksManagement {

    static HashMap<String, Integer> students = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    static void addStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (students.containsKey(name)) {
            System.out.println("Student already exists!");
            return;
        }

        System.out.print("Enter Marks: ");
        int marks = Integer.parseInt(sc.nextLine());

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Enter between 0 and 100.");
            return;
        }

        students.put(name, marks);
        System.out.println("Student added successfully!");
    }

    static void updateMarks() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (students.containsKey(name)) {

            System.out.print("Enter New Marks: ");
            int marks = Integer.parseInt(sc.nextLine());

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks!");
                return;
            }

            students.put(name, marks);

            System.out.println("Marks updated successfully!");

        } else {
            System.out.println("Student not found!");
        }
    }

    static void searchStudent() {

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (students.containsKey(name)) {

            System.out.println("Student Name: " + name);
            System.out.println("Marks: " + students.get(name));

        } else {
            System.out.println("Student not found!");
        }
    }

    static void highestMarks() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        String topper = "";
        int maxMarks = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : students.entrySet()) {

            if (entry.getValue() > maxMarks) {
                maxMarks = entry.getValue();
                topper = entry.getKey();
            }
        }

        System.out.println("Topper: " + topper);
        System.out.println("Highest Marks: " + maxMarks);
    }

    static void averageMarks() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        int total = 0;

        for (int marks : students.values()) {
            total += marks;
        }

        double average = (double) total / students.size();

        System.out.println("Average Marks: " + average);
    }

    static void displayPassedStudents() {
        boolean found = false;
        System.out.println("Students who passed:");
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            if (entry.getValue() >= 35) {

                System.out.println(
                    "Name: " + entry.getKey() +
                    " | Marks: " + entry.getValue()
                );

                found = true;
            }
        }

        if (!found) {
            System.out.println("No students passed!");
        }
    }

    static void displayAllStudents() {

        if (students.isEmpty()) {
            System.out.println("No student records found!");
            return;
        }

        System.out.println("----- ALL STUDENTS -----");
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(
                "Name: " + entry.getKey() +
                " | Marks: " + entry.getValue()
            );
        }
    }

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n===== STUDENT MARKS MANAGEMENT =====");
            System.out.println("1. Add Student Marks");
            System.out.println("2. Update Marks");
            System.out.println("3. Search Student Marks");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Display All Students");
            System.out.println("8. Exit");

            System.out.print("Enter Your Choice: ");

            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    updateMarks();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    highestMarks();
                    break;

                case 5:
                    averageMarks();
                    break;

                case 6:
                    displayPassedStudents();
                    break;

                case 7:
                    displayAllStudents();
                    break;

                case 8:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

