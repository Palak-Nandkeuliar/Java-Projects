import java.util.*;
class amt
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        String name;
        double rate;
        int quantity;
        double amt;
        System.out.print("Enter product name: " );
        name=sc.next();
        System.out.print("Enter rate: " );
        rate=sc.nextDouble();
        System.out.print("Enter quantity: " );
        quantity=sc.nextInt();
        amt=rate*quantity;
        System.out.println("Enter amount: " + amt );
        if(amt>=10000)
        {
          System.out.println("Great Shopping");
          System.out.println("Have a great day");
        }
        else
        {
          System.out.println("Shop more next time ");
          System.out.println("To get your discount");
        }  
    }
}