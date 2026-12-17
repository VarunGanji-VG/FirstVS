import java.util.Scanner;
 class practice3 {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("*** SWAPPING OF TWO NUBERS***");
         System.out.println("ENTER THE FIRST NUMBER");
         int a=sc.nextInt();
         System.out.println("ENTER THE SECOND NUMBER");
         int b=sc.nextInt();
         System.out.println("BEFORE SWAPPING");
         System.out.println("a is :"+a);
         System.out.println("b is :"+b);
         System.out.println("AFTER SWAPPING");
        a=a+b;// a=a*b;
        b=a-b; //b=a/b;
         a=a-b;//a=a/b;
         System.out.println(a);
         System.out.println(b);
     }
}
