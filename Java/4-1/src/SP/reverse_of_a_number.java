package SP;

public class reverse_of_a_number {
    public static void main(String[] args) {
         int n=912135916;
        int count=0;
        int rem=0;
        while (n>0)
        {
            count++;
            rem=rem*10+n%10;

            n=n/10;
        }
        //System.out.println( rem + " ");
        System.out.println(count);


    }
}
