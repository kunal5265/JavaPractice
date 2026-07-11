 import java.util.Scanner;
 class printbuidling 
{
    public static void main(String  args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of arrays");
        int n=sc.nextInt();
        int[] heights=new int[n];
        System.out.println("Enter the heights of the buildings");
        for(int i=0;i<n;i++)
        {
            heights[i]=sc.nextInt();
        }
        printBuildings(heights);
    }

    public static void printBuildings(int heights[])
    {
        int n=heights.length;
        int maxHeight=Integer.MIN_VALUE;
        for(int i=0;i<n;i++)
        {
            int currBuildingHeight=heights[i];
            maxHeight=Math.max(maxHeight,currBuildingHeight);
        }
        int total_number_of_lines=maxHeight;
        int currFloor=total_number_of_lines;
        while(currFloor>0)
        { // go to every buidling and check if currFloor is their or not
            for(int i=0;i<n;i++)
            {
                int currBuildingHeight=heights[i];
                if(currFloor<=heights[i])
                {
                    System.out.print("*\t");
                }
                else
                {
                    System.out.print("\t");
                }
            }

            System.out.println();// go to next line
            currFloor--;
        }

    }
    
}
