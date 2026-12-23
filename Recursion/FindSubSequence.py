s = input("enter the string: ")
proc = ""
unproc = s
def Subseq(proc,unproc):
    if(len(unproc)==0):
        print(proc)
    else:
        ch = unproc[0]
        Subseq(proc+ch, unproc[1:])
        Subseq(proc, unproc[1:])
Subseq(proc,unproc) 