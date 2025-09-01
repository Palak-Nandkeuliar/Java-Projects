import java.util.*;
class display5
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        int n, i;
        System.out.print("Enter a number: " );
        n=sc.nextInt();
        for(i=n;i>=1;i--)
        {
           System.out.println(i);
        }
    }
}