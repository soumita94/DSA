'''This was an Amazon Interview question it says in how many ways u can achive a given number from throwing a dice'''

p = ""
up = 4
ans = []
def DiceThrow(p,up,ans):
    if(up==0):
        #print(p)
        ans.append(int(p))
        return 
    else:
        for i in range(1,7):
            #print(i)
            if(i<=up):
                #print(p)
                DiceThrow(p+str(i),up-i,ans)
    return ans
print(DiceThrow(p,up,ans))
