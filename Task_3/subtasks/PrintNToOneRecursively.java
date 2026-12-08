import java.util.Scanner;

public class PrintNToOneRecursively {
    static void printDescending(int n) {
        if (n == 0) {
            return;
        }
        System.out.print(n + " ");
        printDescending(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        printDescending(n);
        sc.close();
    }
}
// Time Complexity: O(n)
// Auxiliary Space: O(n) due to the recursion call stack
