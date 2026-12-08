import java.util.Scanner;

public class RepeatingNumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n * 3; j++) {
                System.out.print(((j - 1) % 3 + 1) + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
// Each row prints: 1 2 3 repeated N times.
// Time Complexity: O(n^2)
// Auxiliary Space: O(1)
