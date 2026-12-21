arr = [2, 4, 3, 8, 10, 19]
target = int(input("enter the number u want to search from this array: "))
ind = 0
find = -1
def Find(arr,target,ind,find):
    if(ind==len(arr)-1 and arr[ind]!=target):
        return find
    else:
        if(arr[ind]==target):
            find = ind
            return find
        else:
            return Find(arr,target,ind+1,find)
find = Find(arr,target,ind,find)
if(find==-1):
    print("the element does not exist in the array")
else:
    print("the element found at ",find)
        

