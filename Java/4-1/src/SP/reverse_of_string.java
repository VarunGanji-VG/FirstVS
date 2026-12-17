package SP;
import java.util.Scanner;
public class reverse_of_string {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string ");
        String s=sc.nextLine();
        int len=s.length();
        String rev="";
        for(int i=len-1;i>=0;i--)
        {
            rev=rev+s.charAt(i);

        }System.out.println("The Length of the String is : "+len);
        System.out.println("The Reverse of a String is : "+rev);
    }
}
/*
out put:
enter the string
varun
The Length of the String is : 5
The Reverse of a String is : nurav

 */