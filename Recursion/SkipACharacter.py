'''Q.- You are given a string and a target character, you have to return the modified version of the string that is not containing any target character and all other character remains same, for e.g- s = "baccad" becomes "bccd" for target="a" '''

s = input("enter your string: ")
target = input("enter the target character: ")
ans = ""
ind = 0
def SkipCharacter(s,target,ans,ind):
    if(ind==len(s)-1):
        if(s[ind]==target):
            return ans
        ans+=s[ind]
        return ans
    else:
        if(s[ind]==target):
            return SkipCharacter(s,target,ans,ind+1)
        else:
            ans+=s[ind]
            return SkipCharacter(s,target,ans,ind+1)
print(SkipCharacter(s,target,ans,ind))




