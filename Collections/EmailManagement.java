
import java.util.HashSet;
import java.util.Scanner;

public class EmailManagement {

    public static void main(String[] args) {

        HashSet<String> emails = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== UNIQUE EMAIL MANAGEMENT =====");
            System.out.println("1. Add Email");
            System.out.println("2. Search Email");
            System.out.println("3. Remove Email");
            System.out.println("4. Display All Emails");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter email address: ");
                    String email = sc.nextLine();

                    if (emails.add(email)) {
                        System.out.println("Email added successfully!");
                    } else {
                        System.out.println("Duplicate email! Email already exists.");
                    }
                    break;

                case 2:
                    System.out.print("Enter email to search: ");
                    String searchEmail = sc.nextLine();

                    if (emails.contains(searchEmail)) {
                        System.out.println("Email found: " + searchEmail);
                    } else {
                        System.out.println("Email not found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter email to remove: ");
                    String removeEmail = sc.nextLine();

                    if (emails.remove(removeEmail)) {
                        System.out.println("Email removed successfully!");
                    } else {
                        System.out.println("Email not found!");
                    }
                    break;

                case 4:
                    if (emails.isEmpty()) {
                        System.out.println("No emails available.");
                    } else {
                        System.out.println("\nUnique Email Addresses:");
                        for (String e : emails) {
                            System.out.println(e);
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Email Management System...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 5);

        sc.close();
    }
}
