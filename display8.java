class display8
{
    public static void main()
    {
        display8 obj=new display8();
        obj.amt();
    }
    void amt()
    {
        int rate=20;
        double quantity=100.0;
        System.out.println("Amount is" + (rate*quantity));
    }
}