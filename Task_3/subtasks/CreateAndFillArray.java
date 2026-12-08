import java.util.Scanner;

public class CreateAndFillArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }

        System.out.print("Array: ");
        for (int value : arr) {
            System.out.print(value + " ");
        }
        sc.close();
    }
}
// Time Complexity: O(n)
// Auxiliary Space: O(n) for the created array
