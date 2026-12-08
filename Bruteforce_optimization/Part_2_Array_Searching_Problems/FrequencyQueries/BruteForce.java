import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int q = sc.nextInt();
        while (q-- > 0) {
            int key = sc.nextInt(), count = 0;
            for (int x : a) if (x == key) count++;
            System.out.println(key + " occurs " + count + " time(s)");
        }
    }
}
