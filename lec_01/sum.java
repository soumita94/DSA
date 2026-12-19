import java.util.Scanner;

class Main{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the first number: \n");
        int a = input.nextInt();
        System.out.println("enter the second number: \n");
        int b = input.nextInt();
        int c = a+b;
        System.out.println("the sum of two values are: \n"+ c);
    }
}