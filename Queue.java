import java.util.*;

public class Queue 
{
    public static void main(String[] args) 
    {
    
        Scanner in = new Scanner(System.in);
        int n,choice,f=-1,r=-1,prg=0,var;
        System.out.println("Enter the size of the queue:");
        n = in.nextInt();
        int[] q = new int[n];
        while (prg != 1)
    {
        System.out.println("\nEnter 1 for Delete Element"
             + "\nEnter 2 for Enter Element"
             + "\nEnter 3 for Peek"
             + "\nEnter 4 to Display Queue"
             + "\nEnter 5 to end the program\n\n");
        choice = in.nextInt();

        switch (choice)
        {
            case 1:
                if (f == -1 || f > r)
                {
                    System.out.println("\nQueue condition: Underflow\n");
                }
                else
                {
                    System.out.println("\nRemoved element: " + q[f]);
                    f++;
                }
                break;

            case 2: 
                if (r == (n-1))
                {
                    System.err.println("\nQueue condition: Overflow\n");
                }
                else
                {
                    if (f == -1) f = 0; 
                    System.out.println("\nEnter Variable: ");
                    var = in.nextInt();
                    q[++r] = var;
                    System.out.println("Element enqueued successfully\n");
                }
                break;

            case 3: 
                if (f == -1 || f > r)
                {
                    System.out.println("\nQueue is Empty\n");
                }
                else
                {
                    System.out.println("\nFront element is: " + q[f]);
                }
                break;

            case 4: 
                if (f == -1 || f > r)
                {
                    System.out.println("\nNo element present in queue\n");
                }
                else
                {
                    System.out.println("\nQueue elements: ");
                    for (int i = f; i <= r; i++)
                        System.out.print(q[i] + " ");
                    System.out.println();
                }
                break;

            case 5:
                prg = 1;
                System.out.println("\nProgram Terminated!");
                break;

            default:
                System.out.println("\nWrong Input\n");
        }
    }

    // delete[] queue;  Not needed in Java as garbage collection handles it
    }

}
