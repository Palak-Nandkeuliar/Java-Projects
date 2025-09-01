import java.util.*;
class age1
{
    public static void main()
    {
        Scanner sc= new Scanner(System.in);
        int age;
        System.out.print("Enter age " );
        age=sc.nextInt();
        if(age>=18)
            System.out.println("Major");
        else
            System.out.println("Minor");
    }
}