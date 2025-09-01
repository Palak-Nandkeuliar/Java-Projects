import java.util.*;
class BookFair
{
    String Bname;
    double price;
    double discount;
    BookFair()
    {
        Bname="";
        price=0.0;
        discount=0.0;
    }
    void main()
    {
        BookFair obj=new BookFair();
        obj.input();
        obj.calculate();
        obj.display();
    }
    void input()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter name: " );
        Bname=sc.next();
        System.out.print("Enter price: " );
        price=sc.nextDouble();
    }
    void calculate()
    {
        if(price<=1000)
        {
           discount=price*2/100;
           price=price-discount;
        }
        else if(price>=1000 && price<=3000)
        {
           discount=price*10/100;
           price=price-discount;
        }
        else if(price>=3000)
        {
           discount=price*15/100;
           price=price-discount;
        }
    }
    void display()
    {
        System.out.println("The name of the book is: " + Bname);
        System.out.print("Total price: " + price);
    }
}