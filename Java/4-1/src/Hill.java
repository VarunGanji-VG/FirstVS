import java.util.Scanner;
 class Hill {
     public static void main(String[] args) {
         Scanner Sc=new Scanner(System.in);
         System.out.println("enter the number");
         int a=Sc.nextInt();
         System.out.println("enter the String");
         String s=Sc.next();
         System.out.println("enter the Double value");
        Double d=Sc.nextDouble();
         System.out.println("enter the Character");
         char c=Sc.next().charAt(0);
         System.out.println("the number is :" + a);
         System.out.println("the String is :" + s);
         System.out.println("the Double is :" + d);
         System.out.println("the Character  is :" + c);
     }
}
