import java.util.Scanner;
public class Summation
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first number");
        int m = sc.nextInt();
        System.out.println("enter the second number");
        int n = sc.nextInt();
        int x=0;
        for (int i =m; i <=n; i++) {
            x +=i;
            System.out.println(x);
        }
    }}