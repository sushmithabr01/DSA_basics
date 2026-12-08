
import java.util.Scanner;
import java.util.TreeSet;

public class ProductCategoryManagement {

    public static void main(String[] args) {

        TreeSet<String> categories = new TreeSet<>();
        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n===== PRODUCT CATEGORY MANAGEMENT =====");
            System.out.println("1. Add Category");
            System.out.println("2. Display Categories");
            System.out.println("3. Search Category");
            System.out.println("4. Remove Category");
            System.out.println("5. Display First and Last Category");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter category name: ");
                    String category = sc.nextLine();

                    if (categories.add(category)) {
                        System.out.println("Category added successfully!");
                    } else {
                        System.out.println("Category already exists!");
                    }
                    break;

                case 2:
                    if (categories.isEmpty()) {
                        System.out.println("No categories available.");
                    } else {
                        System.out.println("\nProduct Categories:");
                        for (String c : categories) {
                            System.out.println(c);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter category to search: ");
                    String searchCategory = sc.nextLine();

                    if (categories.contains(searchCategory)) {
                        System.out.println("Category found: " + searchCategory);
                    } else {
                        System.out.println("Category not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter category to remove: ");
                    String removeCategory = sc.nextLine();

                    if (categories.remove(removeCategory)) {
                        System.out.println("Category removed successfully!");
                    } else {
                        System.out.println("Category not found!");
                    }
                    break;

                case 5:
                    if (categories.isEmpty()) {
                        System.out.println("No categories available.");
                    } else {
                        System.out.println("First Category: " + categories.first());
                        System.out.println("Last Category: " + categories.last());
                    }
                    break;

                case 6:
                    System.out.println("Exiting Product Category Management...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }
}
