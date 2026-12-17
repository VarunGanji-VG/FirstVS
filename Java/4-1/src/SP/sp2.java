package SP;
import java.util.Scanner;
public class sp2 {
    public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter tne number");
            int n=sc.nextInt();
            int count=0;
        if (n % 2 == 0) {
            if(n%6==0 && n%8==0)
            {
                count++;
            }

        }System.out.println(count);



    }
}
