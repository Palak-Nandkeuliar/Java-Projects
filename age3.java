import java.util.*;
class age3
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        age3 obj=new age3();
        int a;
        System.out.print("Enter age: " );
        a=sc.nextInt();
        String result=obj.ma(a);
        System.out.println("The person is: " + result);
    }
    String ma(int age)
    {
        String s;
        if(age>=18)
          s="major";
        else
          s="minor";
        return s;   
    }
}