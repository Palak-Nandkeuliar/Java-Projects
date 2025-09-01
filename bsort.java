import java.util.*;
class bsort
{
    public static void main()
    {
        int a[]=new int[10];
        for(int i=0;i<10;i++)
        {
            Scanner sc=new Scanner(System.in);
            a[i]=sc.nextInt();
        }
        for(int j=0;j<9;j++)
        {
            if(a[j]>a[j+1])
            {
                int temp=a[j];
                a[j]=a[j+1];
                a[j+1]=temp;
            }
        }
        System.out.println("Array in descending order");
        for(int i=0;i<10;i++)
           System.out.println(a[i]);
    }
}