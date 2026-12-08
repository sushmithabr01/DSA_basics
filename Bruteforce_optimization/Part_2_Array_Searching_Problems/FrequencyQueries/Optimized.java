import java.util.*;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) { int x = sc.nextInt(); freq.put(x, freq.getOrDefault(x, 0) + 1); }
        int q = sc.nextInt();
        while (q-- > 0) { int key = sc.nextInt(); System.out.println(key + " occurs " + freq.getOrDefault(key, 0) + " time(s)"); }
    }
}
