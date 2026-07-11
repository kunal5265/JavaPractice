import java.util.Scanner;
class factorial
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        int n,fact=1;
        System.out.println("enter th enumber to find factorial");
        n=sc.nextInt();
        for(int i=0;i<n;i++)
        {
            fact=fact*n;
        }
        System.out.println("factorial of "+n+" is "+fact);
        sc.close();
    }
}
