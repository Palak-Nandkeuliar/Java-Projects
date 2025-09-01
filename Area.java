import java.util.*;
class Area
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in); 
        int choice;
        do{
        System.out.println("Area menu: ");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Square");
        System.out.println("4. Exit");
        System.out.print("Enter choice: " );
        choice=sc.nextInt();
        switch(choice)
        {
            case 1: int r= 5;
                    System.out.println("The area of circle is " +(3.14*r*r));
                    break;
            case 2: int l=100;
                    int b=20;
                    System.out.println("The area of rectangle is " +(2*(l+b)));
                    break;
            case 3: int s=50;
                    System.out.println("The area of square is " +(s*s));
                    break;
            case 4: break;        
            default: System.out.println("Wrong input");
                     break;
        }
    }while(choice!=4);
    
  }
}