import java.util.*;
class Area3
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in); 
        int choice;
        double l, b, r;
        System.out.println("Area menu: ");
        System.out.println("1. Rectangle");
        System.out.println("2. Circle");
        System.out.print("Enter choice: " );
        choice=sc.nextInt();
        switch(choice)
        {
            case 1: System.out.print("Enter length: " );
                    l=sc.nextDouble(); 
                    System.out.print("Enter breadth: " );
                    b=sc.nextDouble();
                    System.out.println("The area of rectangle is " +(2*(l+b)));
                    break;
            case 2: System.out.print("Enter radius: " );
                    r=sc.nextDouble();
                    System.out.print("The area of circle is " +(3.14*r*r));
                    break;
            default: System.out.println("Wrong input");
                     break;
        }
    }
}