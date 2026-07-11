import java.util.Scanner;
class prime
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        int n;
        System.out.println("enter th enumber to check it is prime or not");
        n=sc.nextInt();
        int flag=0;
        for(int i=2;i<n;i++)
        {
            if(n%i==0)
            {
                flag=1;
                break;
            }
        }
        if(flag==0)
            System.out.println(n+" is a prime number");
        else
            System.out.println(n+" is not a prime number");
        sc.close();
    }
}
