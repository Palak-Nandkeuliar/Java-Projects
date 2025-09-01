import java.util.*;
class amount
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int qty, i=1;
        double rate, amt;
        while(i<=3)
       {
        System.out.print("Enter rate: " );
        rate=sc.nextDouble();
        System.out.print("Enter quantity: " );
        qty=sc.nextInt();
        amt=rate*qty;
        System.out.println("Amount is: " + amt);
        i++;
       }
    }
}