import java.util.Scanner;

class Floor{
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        int[] nums = new int[7];
        System.out.println("enter the elements in the array: ");
        for(int i=0; i<nums.length; i++)
        {
            nums[i] = input.nextInt();
        }
        System.out.println("enter the target element: ");
        int target = input.nextInt();
        int low = 0, high = nums.length-1;
        int mid = 0;
        int maxi = -1;
        while(low<=high)
        {
            mid = (low+high)/2;
            if(nums[mid]>target)
            {
                high = mid-1;
            }
            else
            {
                if(nums[mid]>maxi)
                {
                    maxi = nums[mid];
                    low = mid+1;
                }
                else
                    break;
            }
        }
        System.out.println("the Floor number is: "+maxi);

    }
}
