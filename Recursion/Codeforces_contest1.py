t = int(input())
for i in range(t):
    el = list(map(int,input().split(' ')))
    a = el[0]
    d = el[1]
    l = el[2]
    r = el[3]
    k = el[4]
    i = 1
    while(i<=k):
        if(a in range(l,r)):
            a = r+1
            i+=1
        else:
            a+=d
            i+=1
        l+=1
        r+=1
    print(a)
    