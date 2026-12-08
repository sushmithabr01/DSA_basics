import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); int[] a=new int[n]; for(int i=0;i<n;i++)a[i]=sc.nextInt();
        if(n<2){System.out.println("Need at least two elements");return;}
        int max=Integer.MIN_VALUE; for(int i=0;i<n;i++)for(int j=i+1;j<n;j++)max=Math.max(max,a[i]+a[j]);
        System.out.println("Maximum pair sum = "+max);
    }
}
