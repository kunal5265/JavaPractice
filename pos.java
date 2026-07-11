import java.util.Scanner;
class pos
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter a number");
        n=sc.nextInt();
    if(n>0)
    {
        System.out.println("postive number");

    }
    else if(n==0)
    {
        System.out.println("neihter positive nor negative");
    }
    else
    {
        System.out.println("negative number");
    }
    sc.close();
}
}