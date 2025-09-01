import java.util.*;
class discount1
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int choice;
        do{
        System.out.println("Discount menu: ");
        System.out.println("1. Shoes");
        System.out.println("2. Bags");
        System.out.println("3. Bottles");
        System.out.println("4. Tiffins");
        System.out.println("5. Exit");
        System.out.print("Enter choice: " );
        choice=sc.nextInt();
        switch(choice)
        {
            case 1: System.out.println("The discount you will get is 100 rupees ");
                    break;
            case 2: System.out.println("The discount you will get is 150 rupees ");
                    break;
            case 3: System.out.println("The discount you will get is 50 rupees ");
                    break;
            case 4: System.out.println("The discount you will get is 100 rupees ");
            case 5: break;        
            default: System.out.println("Wrong input");
                    break;
        }
    }while(choice!=5);
}
}