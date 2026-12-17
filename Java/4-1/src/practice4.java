import java.util.Scanner;
class practice4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the first number");
        int m = sc.nextInt();
        System.out.println("enter the second number");
        int n = sc.nextInt();
        System.out.println("******************************");
        int count = 0;
        while (m < n) {
            if (m % 2 == 0) {
                System.out.println("even numbers is ***:" + m);
                count++;
                System.out.println("count is :"+count);
            }
            m++;

        }
    }}

