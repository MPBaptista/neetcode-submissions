class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        setS = list()
        setT = list()

        for i in s:
            setS.append(i) 

        for i in t:
            setT.append(i) 
        
        return sorted(setS) == sorted(setT)
        