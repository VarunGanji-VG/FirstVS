import java.util.Scanner;
 class Practice2 {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("welcome to my kingdom");
         System.out.println("enter the registration details");
         System.out.println("enter the name");
         String s=sc.next();
         System.out.println("enter the mail id");
         String t=sc.next();
         System.out.println("enter the user name");
         String u=sc.next();
         System.out.println("enter the password");
         int a=sc.nextInt();
         System.out.println("thank you for registration");
         System.out.println("----------------------------");
         System.out.println("enter 1 for login");
         System.out.println("enter 2 for exit");
         int b=sc.nextInt();
         if(b==1)
         {
             System.out.println("enter the user name");
             String num=sc.next();
             System.out.println("enter the password");
             int psw=sc.nextInt();
             if(u.equals(num)&& a==psw)
             {
                 System.out.println("enter the first value for calculation");
                 int i=sc.nextInt();
                 System.out.println("enter the second value");
                 int j=sc.nextInt();
                 System.out.println("enter the 1 for addition");
                 System.out.println("enter the 2 for substraction");
                 System.out.println("enter the 3 for multipication");
                 System.out.println("enter the 4 for division");
                 int k=sc.nextInt();
                 switch (k){
                     case 1:
                         System.out.println("the summation of "+i+"and "+j+"is :"+(i+j));
                         break;
                     case 2:
                         System.out.println("the sub of "+i+"and "+j+"is :"+(i-j));
                         break;
                     case 3:
                         System.out.println("the mul of "+i+"and "+j+"is :"+(i*j));
                         break;
                     case 4:
                         System.out.println("the division of "+i+"and "+j+"is :"+(i%j));
                         break;
                     default:
                         System.out.println("invalid input");

                 }
             }else{
                 System.out.println("invalid / incorrect input");
             }
         }else if(a==2){
             System.out.println("thanks for visiting");
         }else{
             System.out.println("invalid iput");
         }

     }
}
