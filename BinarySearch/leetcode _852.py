class Solution:
    def peakIndexInMountainArray(self, arr: list[int]) -> int:
        low = 0
        high = len(arr)-1
        mid = 0
        while(True):
            mid = (low+high)//2
            if(arr[mid]>arr[mid+1] and arr[mid]>arr[mid-1]):
                return mid
            elif(arr[mid]>arr[mid+1] and arr[mid]<arr[mid-1]):
                 # the mid element is in the decending half only
                high = mid-1
            else:
                low = mid+1
        
