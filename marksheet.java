import java.util.Scanner;
class marksheet
{
    public static void main(String args[])
    {
        Scanner sc= new Scanner(System.in);
        int marks;
        System.out.println("Enter marks");
        marks=sc.nextInt();
        if(marks>=90)
        {
            System.out.println("excellent");
        }
        else if(marks>=80 && marks<90)
        {
            System.out.println("very good");
        }
        else if(marks>=60 && marks<80)
        {
            System.out.println("Good");
        }
        else if(marks>=45 && marks<60)
        {
            System.out.println("Average");
        }
        else if(marks>=33 && marks<45)
        {
            System.out.println("can do better");
        }
        else
        {
            System.out.println("work hard");
        }
        sc.close();
    }
}
