import java.util.*;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); Set<Integer> seen=new HashSet<>();
        int[] a=new int[n]; for(int i=0;i<n;i++)a[i]=sc.nextInt(); int target=sc.nextInt();
        for(int x:a){int need=target-x;if(seen.contains(need)){System.out.println(need+" + "+x);return;}seen.add(x);}
        System.out.println("No pair found");
    }
}
