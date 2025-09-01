import java.util.*;
public class alphabet
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        char alphabet;
        System.out.print("Enter the alphabet: " );
        alphabet=sc.next().charAt(0);
        switch (alphabet)
        {
          case 'a': System.out.println("Apple");
                    break;
          case 'b': System.out.println("Ball");
                    break;
          case 'c': System.out.println("Cat");
                    break;
          case 'd': System.out.println("Dog");
                    break;
          case 'e': System.out.println("Elephant");
                    break;
          case 'f': System.out.println("Fish");
                    break;
          default : System.out.println("Wrong Input");
                    break;
        }
    }
}