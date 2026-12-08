import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); int n=sc.nextInt(); long sum=0;
        if(n>1){sum=1;for(int i=2;i<=n/i;i++)if(n%i==0){sum+=i;if(i!=n/i)sum+=n/i;}}
        System.out.println(n>1&&sum==n?"Perfect Number":"Not a Perfect Number");
    }
}
