import java.util.*;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        List<Integer> result = new ArrayList<>();
        for (int x : a) if (!result.contains(x)) result.add(x);
        System.out.println(result);
    }
}
