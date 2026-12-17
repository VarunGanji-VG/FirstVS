package SP;

import java.util.Scanner;

public class prime_no_range
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        //System.out.println("enter m value");
       // int m= sc.nextInt();
        //System.out.println("enter n value");
        //int n=sc.nextInt();
        int count=0;
        for (int i=1;i<=100;i++)
        {
            for (int j=2;j<i-1;j++)
            {
                if(i%j==0)
                {
                    count++;
                }
            }
            if (count == 0) {
                System.out.println("prime numbers");
                System.out.println(i);
            }
            else{
                count=0;
            }
        }
        System.out.println();



    }

}
