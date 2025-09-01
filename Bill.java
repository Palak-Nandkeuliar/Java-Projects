import java.util.*;
class Bill
{
   public static void main()
   {
       Scanner sc=new Scanner(System.in);
       String name;
       int units;
       double charge=0.0;
       double amt=0.0;
       System.out.print("Enter Customer's Name: " );
       name=sc.next();
       System.out.print("Enter No. of Calls: " );
       units=sc.nextInt();
       if(units<=100)
       {
           charge=units*0.6;
       }
       else if(units<=200)
       {
           charge=units*0.80;
       }
       else if(units<=300)
       {
           charge=units*1.20;
       }
       else 
       {
           charge=units*1.50;
       }
       amt=charge+125;
       System.out.println("Customer's Name: " + name);
       System.out.println("Units Consumed " + units);
} 
}