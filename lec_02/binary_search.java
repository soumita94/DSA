import java.util.Scanner;
class BinarySearch{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int[] nums = new int[5];
        System.out.println("enter the 5 numbers in sorted order: ");
        for(int i = 0;i<5; i++)
        {
            int el = input.nextInt();
            nums[i] = el;
        }
        // applying binary search to search a particular element from the array
        System.out.println("enter the number to search:\n");
        int el = input.nextInt();
        int find = 0;
        int low = 0;
        int high = nums.length -1;
        int mid = 0;
        while(low<=high)
        {
            mid = (low+high)/2;
            if(nums[mid]==el)
            {
                find = 1;
                break;
            }
            else if(el>nums[mid])
            {
                low = mid+1;
            }
            else
            {
                high = mid-1;
            }
            
        }
        if(find==0)
        {
            System.out.println("the element does not exist in the array");
        }
        else
        {
            System.out.println("the element found at: "+mid);
        }
    }
}