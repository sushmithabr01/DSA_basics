
import java.util.LinkedList;
import java.util.Scanner;
public class BrowserHistoryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedList<String> history = new LinkedList<>();
        int choice;
        do {
            System.out.println("\n===== BROWSER HISTORY MANAGEMENT =====");
            System.out.println("1. Visit Website");
            System.out.println("2. Display Browsing History");
            System.out.println("3. Remove Particular URL");
            System.out.println("4. Recently Visited Website");
            System.out.println("5. Clear Browsing History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter website URL: ");
                    String url = sc.nextLine();
                    history.add(url);

                    System.out.println("Website visited successfully!");
                    break;
                case 2:
                    if (history.isEmpty()) {
                        System.out.println("No browsing history available!");
                    } else {
                        System.out.println("\nBrowsing History:");

                        for (String website : history) {
                            System.out.println(website);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter URL to remove: ");
                    String removeUrl = sc.nextLine();

                    if (history.remove(removeUrl)) {
                        System.out.println("URL removed successfully!");
                    } else {
                        System.out.println("URL not found in history!");
                    }
                    break;

                case 4:
                    if (history.isEmpty()) {
                        System.out.println("No recently visited website!");
                    } else {
                        System.out.println("Most Recently Visited Website: "
                                + history.getLast());
                    }
                    break;

                case 5:
                    history.clear();
                    System.out.println("Complete browsing history cleared!");
                    break;

                case 6:
                    System.out.println("Exiting Browser History Management...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
