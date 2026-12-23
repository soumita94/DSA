class Solution:
    def letterCombinations(self, digits: str) -> list[str]:
        ans = []
        p = ""
        up = digits
        letter_map = {
            '2' : ['a','b','c'],
            '3' : ['d','e','f'],
            '4' : ['g','h','i'],
            '5' : ['j','k','l'],
            '6' : ['m','n','o'],
            '7' : ['p','q','r','s'],
            '8' : ['t','u','v'],
            '9' : ['w','x','y','z'],
        }
        def FindComb(p,up,ans):
            if(len(up)==0):
                ans.append(p)
                return ans
            else:
                n = up[0]
                print(n)
                ch = letter_map[n]
                for el in ch:
                    FindComb(p+el,up[1:],ans)
        FindComb(p,up,ans)
        return ans

                


