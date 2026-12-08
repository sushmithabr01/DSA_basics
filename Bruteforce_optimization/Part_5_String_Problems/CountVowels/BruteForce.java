import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); String s=sc.nextLine(); int count=0; String vowels="aeiouAEIOU";
        for(int i=0;i<s.length();i++){boolean found=false;for(int j=0;j<vowels.length();j++)if(s.charAt(i)==vowels.charAt(j))found=true;if(found)count++;}
        System.out.println("Vowel count = "+count);
    }
}
