import java.util.*;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Set<Integer> seen = new HashSet<>(); boolean found = false;
        for (int x : a) if (!seen.add(x)) { found = true; break; }
        System.out.println(found ? "Contains duplicates" : "No duplicates");
    }
}
