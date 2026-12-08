import java.util.Scanner;
public class BruteForce {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); String a=sc.nextLine(),b=sc.nextLine();
        if(a.length()!=b.length()){System.out.println("Not Anagrams");return;}
        boolean ok=true; boolean[] used=new boolean[b.length()];
        for(int i=0;i<a.length();i++){boolean found=false;for(int j=0;j<b.length();j++)if(!used[j]&&a.charAt(i)==b.charAt(j)){used[j]=true;found=true;break;}if(!found){ok=false;break;}}
        System.out.println(ok?"Anagrams":"Not Anagrams");
    }
}
