import java.util.Scanner;
class Kite
{
    void Hike()
    {
        int a=5;
        System.out.println("hello mike");
        System.out.println("the number is:"+a);
    }
}
class Bike
{
    public static void main(String[] args)
    {
        Kite obj=new Kite();
        obj.Hike();
        Scanner Sc=new Scanner(System.in);
        System.out.println("Enter The Number:");
        int b=Sc.nextInt();
        System.out.println("The Number is:"+b);


    }

}

