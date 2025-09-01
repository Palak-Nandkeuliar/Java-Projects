import java.util.*;
class addition
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        addition obj=new addition();
        int n1,n2;
        System.out.print("Enter number 1: " );
        n1=sc.nextInt();
        System.out.print("Enter number 2: " );
        n2=sc.nextInt();
        int result=obj.add(n1,n2);
        System.out.println("Total sum :" + result);
    }
    int add(int x, int y)
    {
        int c= x+y;
        return c;
    }
}