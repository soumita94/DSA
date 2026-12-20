class Fibonacci{
    public static void main(String[] args)
    {
        int res = FindFibo(6);
        System.out.println(res);
    }

    static int FindFibo(int n)
    {
        if(n<2)
            return n;
        else
        {
            return FindFibo(n-1)+FindFibo(n-2);
        }
    }
}