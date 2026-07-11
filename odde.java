import java.util.Scanner;
class odde
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number of integers you want");
        int count =sc.nextInt();
        while(count>0)
        {
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        if (n % 2 == 0) 
            {
            System.out.println(n + " is even.");
        } else {
            System.out.println(n + " is odd.");
        }
        count--;
    }
        sc.close();
    }
}