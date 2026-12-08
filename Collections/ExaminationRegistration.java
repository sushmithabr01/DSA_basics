
import java.util.HashSet;
import java.util.Scanner;

public class ExaminationRegistration {

    public static void main(String[] args) {

        HashSet<Integer> students = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== ONLINE EXAMINATION REGISTRATION =====");
            System.out.println("1. Register Student");
            System.out.println("2. Check Student Registration");
            System.out.println("3. Cancel Registration");
            System.out.println("4. Display Total Participants");
            System.out.println("5. Display All Registered Students");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (students.add(id)) {
                        System.out.println("Student registered successfully!");
                    } else {
                        System.out.println("Student ID already registered!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Student ID to check: ");
                    int searchId = sc.nextInt();

                    if (students.contains(searchId)) {
                        System.out.println("Student is registered.");
                    } else {
                        System.out.println("Student is not registered.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID to cancel: ");
                    int removeId = sc.nextInt();

                    if (students.remove(removeId)) {
                        System.out.println("Registration cancelled successfully!");
                    } else {
                        System.out.println("Student ID not found!");
                    }
                    break;

                case 4:
                    System.out.println("Total Participants: " + students.size());
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No students registered.");
                    } else {
                        System.out.println("Registered Student IDs:");
                        for (int studentId : students) {
                            System.out.println(studentId);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Exiting Examination Registration System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
