import java.util.Arrays;
import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n], result = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int k = 0;
        for (int x : a) if (x != 0) result[k++] = x;
        System.out.println(Arrays.toString(result));
    }
}
