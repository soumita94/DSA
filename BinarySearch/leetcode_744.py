class Solution:
    def nextGreatestLetter(self, letters: list[str], target: str) -> str:
        low = 0
        high = len(letters)-1
        mid = 0
        mini="z"
        #print(max(letters))
        if(target>=max(letters)):
            return letters[0]
        while(low<=high):
            mid = (low+high)//2
            if(letters[mid]<=target):
                low = mid+1
            else:
                if(letters[mid]<mini):
                    mini = letters[mid]
                    high = mid-1
                else:
                    break

        return mini