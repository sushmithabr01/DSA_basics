import java.util.Scanner;
public class Optimized {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); String s=sc.nextLine(); int l=0,r=s.length()-1;
        while(l<r)if(s.charAt(l++)!=s.charAt(r--)){System.out.println("Not Palindrome");return;}
        System.out.println("Palindrome");
    }
}
