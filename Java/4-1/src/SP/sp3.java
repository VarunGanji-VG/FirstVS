package SP;

class sp3
{
   public static void main(String[]args)
   {
     int n=123;
     int sum=0;
     int product=1;
     while(n>0)
        {
            int rem=n%10;
            System.out.println(rem);
            n=n/10;
            sum=sum+rem;
            product=product*rem;

        }
         System.out.println(sum);
         System.out.println(product);
         if(sum==product)
          {
           System.out.println("sum and product are equal");
          }
         else
           System.out.println("sum and product are not equal");
           int sum1=sum+product;
           if (sum1 % 2 == 0)
            {
              System.out.println("sum1 is even");
            }
           else System.out.println("sum1 is not even");


   }
}
