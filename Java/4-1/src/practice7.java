import java.util.Scanner;
public class practice7 {
    public static void main(String[] args) {
      //  Scanner sc=new Scanner(System.in);
        //System.out.println("enter the m value");
        //int m=sc.nextInt();
        //System.out.println("enter the n value");
        //int n=sc.nextInt();
       int position=265;
       int count=0;
       if(position>=1 && position<=26)

            for(char ch='A';ch<='Z';ch++)
            {
                count++;
                if (position == count) {
                    System.out.println(ch);
                }
            }
       else
           System.out.println("invalid number");
            }
    }

