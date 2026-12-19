import java.util.Scanner;

class Search{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int[] nums = new int[5];
        System.out.println("enter the 5 numbers: ");
        for(int i = 0;i<5; i++)
        {
            int el = input.nextInt();
            nums[i] = el;
        }
        // applying linear search to search a particular element from the array
        System.out.println("enter the number to search:\n");
        int el = input.nextInt();
        int find=0;
        int i = 0;
        while(i<nums.length)
        {
            if(nums[i]==el)
            {
                find = 1;
                break;
            }
            i+=1;
        }
        if(find==0)
        {
            System.out.println("The element is not in the array");
        }
        else{
            System.out.println("the element is found at- "+i);
        }
    }
}