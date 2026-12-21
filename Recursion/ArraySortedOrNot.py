n = int(input("enter the sixe of the array: "))
arr = list(map(int,input().split(' ')))
ind = 0
def FindSorted(arr,ind):
    if(ind==len(arr)-1):
        return True
    else:
        return (arr[ind]<=arr[ind+1] and FindSorted(arr,ind+1))

print(FindSorted(arr,ind))