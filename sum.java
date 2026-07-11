import java.util.Scanner;
class sum
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        long n,sum=0;
        System.out.println("enter the no to find sum");
        n=sc.nextLong();
        while(n!=0)
        {
            long rem=n%10;
            sum=sum+rem;
            n=n/10;
        }
        System.out.println("sum of digits is "+sum);
        sc.close();
    }

}
        