import java.util.*;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : a) count.put(x, count.getOrDefault(x, 0) + 1);
        int answer = -1;
        for (int x : a) if (count.get(x) > 1) { answer = x; break; }
        System.out.println(answer == -1 ? "No repeating element" : "First repeating element = " + answer);
    }
}
