import jdk.swing.interop.SwingInterOpUtils;

import java.sql.SQLOutput;
import java.util.Scanner;
public class zomato
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("** WELCOME TO ZOMATO **");
        System.out.println();
        System.out.println("ENTER YOUR  NAME");
        String a=sc.next();
        System.out.println("ENTER YOUR  OTP(one time password)");
        int b=sc.nextInt();
        System.out.println("LOGIN SUCCESS");
        System.out.println();
        System.out.println("Enter 1 for Veg");
        System.out.println("Enter 2 for Non-Veg");
        System.out.println("Enter 3 for Sea Food");
        System.out.println("Enter 4 for Beverages");
        int c=sc.nextInt();
        switch (c)
        {
            case 1:
            {
                System.out.println("You Have Entered Into The Veg Section");
                System.out.println("%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%%");
                System.out.println("enter 1 for Veg Biryani");
                System.out.println("enter 2 Veg Dum Biryani");
                System.out.println("enter 3 for curries, we have curries like ** 1.panner butter masala,2.mixed veg curry,3.aloo,4.Dall ** plz chosse from the above");
                System.out.println("Enter your fav curry");
                int d = sc.nextInt();
                switch (d)
                {
                    case 1:
                        System.out.println("you have selected veg biryani");
                        break;
                    case 2:
                        System.out.println("you have selected veg  dum biryani");
                        break;
                    case 3:
                        System.out.println("we have curries like");
                        System.out.println("enter 1 for paneer butter masala");
                        System.out.println("enter 2 for mixed veg curry");
                        System.out.println("enter 3 for aloo");
                        System.out.println("enter 4 for dall");

                        System.out.println("enter your fav curry");
                        int e = sc.nextInt();

                        switch (e)
                        {
                            case 1:
                                System.out.println("you have selected panner butter masal");
                                break;
                            case 2:
                                System.out.println("you have selected mixed veg curry");
                                break;
                            case 3:
                                System.out.println("you have selected aloo");
                                break;
                            case 4:
                                System.out.println("you have selected Dall");
                                break;

                            default:
                                System.out.println("invalid input");
                        }break;

                    default:
                        System.out.println("invalid input");
                }
            }break;



            case 2:
            {

                System.out.println("You Have Entered Into The Non-Veg Section");
                System.out.println("*************************************************");
                System.out.println("enter 1 Non-Veg Biryani");
                System.out.println("enter 2 Non-Veg Dum Biryani");
                System.out.println(" enter 3 for curries, we have curries like ** 1.Chicken,2.Mutton,3.Keema ,4.Egg ** plz chosse from the above");
                int f=sc.nextInt();
                switch (f)
                {
                    case 1:
                        System.out.println("you have selected Non veg biryani");
                        break;
                    case 2:
                        System.out.println("you have selected  Non veg  dum biryani");
                        break;
                    case 3:
                        System.out.println("you have  curries like");
                        System.out.println("enter 1 for chicken");
                        System.out.println("enter 2 for mutton");
                        System.out.println("enter 3for keema");
                        System.out.println("enter 4 for egg");

                        System.out.println("enter your fav curry");
                        int g= sc.nextInt();

                        switch (g)
                        {
                            case 1:
                                System.out.println("you have selected chicken");
                                break;
                            case 2:
                                System.out.println("you have selected mutton");
                                break;
                            case 3:
                                System.out.println("you have selected keema");
                                break;
                            case 4:
                                System.out.println("you have selected egg");
                                break;
                            default:
                                System.out.println("invalid input");
                        }
                        System.out.println("your curry will get ready sir");
                        break;


                }
            }




        }
    }
}
