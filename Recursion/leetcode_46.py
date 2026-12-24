class Solution:
    def permute(self, nums: list[int]) -> list[list[int]]:
        p = []
        up = nums
        ans = []
        def permutations(p,up,ans):
            if(len(up)==0):
                ans.append(p)
                return ans
            else:
                el = []
                el.append(up[0])
                for i in range(len(p)+1):
                    f = p[0:i]
                    l = p[i:len(p)]
                    print(f)
                    permutations(f+el+l,up[1:],ans)
        permutations(p,up,ans)
        return ans