import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Integer first = null, second = null;
        for (int x : a) {
            if (first == null || x > first) { if (first == null || x != first) second = first; first = x; }
            else if (x != first && (second == null || x > second)) second = x;
        }
        System.out.println(second == null ? "No second-largest distinct element" : "Second largest = " + second);
    }
}
