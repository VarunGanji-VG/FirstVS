package SP;
import java.util.Scanner;
public class String_Polindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the string ");
        String  s=sc.nextLine();
        int len=s.length();
        String rev="";
        for (int i=len-1;i>=0;i--)
        {
            rev=rev+s.charAt(i);
        }
        System.out.println(rev);
        //System.out.println();

        if(s.equals(rev))
        {
            System.out.println("Given string is  polindrome");
        }
        else
            System.out.println("not string polindrome");

    }
}
/*
out put:
Enter the string
atta
atta
Given string is polindrome

 */
