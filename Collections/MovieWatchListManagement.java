
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
public class MovieWatchListManagement {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> movies = new ArrayList<>();
        int choice;
        do {
            System.out.println("\n===== MOVIE WATCHLIST MANAGEMENT =====");
            System.out.println("1. Add Movie");
            System.out.println("2. Remove Watched Movie");
            System.out.println("3. Search Movie");
            System.out.println("4. Display All Movies");
            System.out.println("5. Display Movies Alphabetically");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter movie name: ");
                    String movie = sc.nextLine();
                    boolean exists = false;
                    for (String m : movies) {
                        if (m.equalsIgnoreCase(movie)) {
                            exists = true;
                            break;
                        }
                    }
                    if (!exists) {
                        movies.add(movie);
                        System.out.println("Movie added successfully!");
                    } else {
                        System.out.println("Movie already exists in watchlist!");
                    }
                    break;
                case 2:
                    System.out.print("Enter watched movie name: ");
                    String removeMovie = sc.nextLine();
                    boolean removed = false;
                    for (int i = 0; i < movies.size(); i++) {
                        if (movies.get(i).equalsIgnoreCase(removeMovie)) {
                            movies.remove(i);
                            removed = true;
                            break;
                        }
                    }
                    if (removed) {
                        System.out.println("Movie removed successfully!");
                    } else {
                        System.out.println("Movie not found!");
                    }
                    break;
                case 3:
                    System.out.print("Enter movie name to search: ");
                    String searchMovie = sc.nextLine();
                    boolean found = false;
                    for (String m : movies) {
                        if (m.equalsIgnoreCase(searchMovie)) {
                            found = true;
                            break;
                        }
                    }
                    if (found) {
                        System.out.println("Movie found in watchlist!");
                    } else {
                        System.out.println("Movie not found!");
                    }
                    break;
                case 4:
                    if (movies.isEmpty()) {
                        System.out.println("Watchlist is empty!");
                    } else {
                        System.out.println("\nAll Movies in Watchlist:");
                        for (String m : movies) {
                            System.out.println(m);
                        }
                    }
                    break;
                case 5:
                    if (movies.isEmpty()) {
                        System.out.println("Watchlist is empty!");
                    } else {
                        ArrayList<String> sortedMovies =
                                new ArrayList<>(movies);
                        Collections.sort(
                                sortedMovies,
                                String.CASE_INSENSITIVE_ORDER
                        );
                        System.out.println("\nMovies in Alphabetical Order:");
                        for (String m : sortedMovies) {
                            System.out.println(m);
                        }
                    }
                    break;
                case 6:
                    System.out.println("Exiting Movie Watchlist Management...");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 6);
        sc.close();
    }
}
