class Factorial{
    public static void main(String[] args)
    {
        int el = 5;
        int res = Fact(el);
        System.out.println("the factorial is: "+res);
    }
    static int Fact(int n)
    {
        if(n==0)
            return 1;
        else
        {
            return n*Fact(n-1);
        }
    }
}