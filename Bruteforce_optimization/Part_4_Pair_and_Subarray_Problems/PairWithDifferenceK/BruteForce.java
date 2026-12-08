import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); int[] a=new int[n];
        for(int i=0;i<n;i++)a[i]=sc.nextInt(); int k=Math.abs(sc.nextInt()); boolean found=false;
        for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)if(Math.abs(a[i]-a[j])==k)found=true;
        System.out.println(found?"Pair exists":"No pair exists");
    }
}
