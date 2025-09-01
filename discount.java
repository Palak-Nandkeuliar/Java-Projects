import java.util.*;
class discount
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in); 
        int choice;
        int laptop, tv, mobile; 
        double lprice=0, Tvprice=0, mprice = 0;  
        double ldis, tvdis, mdis;
        System.out.println("Electronics device: ");
        System.out.println("1. Laptop");
        System.out.println("2. TV");
        System.out.println("3. Mobile");
        System.out.print("Enter choice: " );
        choice=sc.nextInt();
        switch(choice)
        {
            case 1: System.out.print("Enter Laptop price: " );
                    laptop=sc.nextInt();
                    ldis=500;
                    System.out.println("Discount: " + ldis);
                    System.out.println("Total amount of laptop: " + (lprice - ldis));
                    break;
            case 2: System.out.print("Enter TV price: " );
                    tv=sc.nextInt();
                    tvdis=1000;
                    System.out.println("Discount: " + tvdis);
                    System.out.println("Total amount of TV: " + (Tvprice - tvdis));
                    break;
            case 3: System.out.print("Enter Mobile price: " );
                    mobile=sc.nextInt();
                    mdis=2000;
                    System.out.println("Discount: " + mdis);
                    System.out.println("Total amount of mobile: " + (mprice - mdis));
                    break;
            default: System.out.println("Wrong input");
                     break;
        }
    }
}