import  java.util.Scanner;
class practice5{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        //System.out.println("enter the first number");
       // int  m=sc.nextInt();
      //  System.out.println("enter the second number");
        //int n=sc.nextInt();
        System.out.println("enter the character");
        char m=sc.next().charAt(0);
        System.out.println("enter the character");
         char n=sc.next().charAt(0);
        //int count=0;
        for(char i=n;i>=m;--i)
        {
            System.out.println("the charcter is :"+i);

        }


    }
}
