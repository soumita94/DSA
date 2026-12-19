import java.util.Scanner;

class Main{
    public static void main(String[] args)
    {
        System.out.println("enter the no. of roll numbers u want to store: ");
        Scanner input = new Scanner(System.in);
        int size = input.nextInt();
        int[] roll_nos = new int[size];
        System.out.println("enter the roll no:\n");
        for(int i = 0;i<size;i++)
        {
            int el = input.nextInt();
            roll_nos[i] = el;
        }
        System.out.println("the array elements are:\n");
        for(int i = 0;i<size;i++)
        {
            System.out.println(roll_nos[i]);
        }
    }
}