import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); String s=sc.nextLine(); String reverse=new StringBuilder(s).reverse().toString();
        System.out.println(s.equals(reverse)?"Palindrome":"Not Palindrome");
    }
}
