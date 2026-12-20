class SumOfDigits{
    public static void main(String[] args)
    {
        int el = 16345;
        int res = SumDig(el);
        System.out.println("the factorial is: "+res);
    }
    static int SumDig(int n)
    {
        if(n==0)
            return 0;
        else
        {
            return (n%10)+SumDig(n/10);
        }
    }
}