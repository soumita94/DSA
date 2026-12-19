class BinarySearch{
    public static void main(String[] args)
    {
        int[] arr = {2,3,4,6,7,9,10,14,17,23,29,30};
        // you are not allowed to use .length method for thsi question
        int low = 0;
        int high = low+1;
        int len = high-low+1;
        int target = 17,mid = 0;
        // First find the scope where the target element is lying 
        while(true)
        {
            if(arr[low]<= target && arr[high]>=target)
            {
                while(low<=high)
                {
                    mid = (low+high)/2;
                    if(arr[mid]==target)
                    {
                        System.out.println("the element has found at: "+mid);
                        break;
                    }
                    else if(arr[mid]>target)
                    {
                        high = mid-1;
                    }
                    else
                    {
                        low = mid+1;
                    }
                }
                break;
            }
            else{
                low = high+1;
                high = low+(2*len)-1;
            }
        }
    }
}