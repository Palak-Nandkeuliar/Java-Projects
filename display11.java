class display11
{
    public static void main()
    {
        display11 obj=new display11();
        obj.area(10);
        obj.area(3,4);
        obj.area(3.56);
    }
    void area(int r)
    {
        System.out.println("Area of circle: " + (3.14*r*r));
    }
    void area(int l, int b)
    {
        System.out.println("Area of rectangle: " + (l*b));
    }
    void area(double s)
    {
        System.out.println("Area of square: " + (s*s));
    }
}