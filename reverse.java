import java.util.Scanner;
public class reverse 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n,rev=0;
        System.out.println("enter the number to reverse");
        n=sc.nextInt();
        while(n>0)
        {
            int dig=n%10;
            rev=rev*10+dig;
            n=n/10;
        }
        System.out.println("reverse of the number is "+rev);
        sc.close();
    }
    

}