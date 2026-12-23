s = input("enter your string: ")
p = ""
up = s
def FindPermutations(p,up):
    if(len(up)==0):
        print(p)
    else:
        ch = up[0]
        for i in range(len(p)+1):
            f = p[0:i]
            l = p[i:len(p)]
            FindPermutations(f+ch+l,up[1:])
FindPermutations(p,up)