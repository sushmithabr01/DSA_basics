import java.util.*;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); Set<Integer> set = new HashSet<>();
        for (int i=0;i<n;i++) set.add(sc.nextInt());
        int m = sc.nextInt(); Set<Integer> result = new LinkedHashSet<>();
        for (int i=0;i<m;i++) { int x=sc.nextInt(); if (set.contains(x)) result.add(x); }
        System.out.println(result);
    }
}
