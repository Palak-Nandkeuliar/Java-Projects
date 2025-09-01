import java.util.*;
class age2
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        int age, i=1;
        String name;
       while(i<=3)
       {
        System.out.print("Enter name: " );
        name=sc.next();
        System.out.print("Enter age: " );
        age=sc.nextInt();
        if(age>=18)
            System.out.println("Major");
        else
            System.out.println("Minor");
        i++;
       }
    }
}