class Solution(object):
    def romanToInt(self, s):
        """
        :type s: str
        :rtype: int
        """
        total =0
        for i in range(len(s)):
            curr = self.value(s[i])
            if i < len(s)-1 and curr < self.value(s[i+1]):
                total -= curr
            else:
                total +=curr
        return total
    def value(self,ch):
        val ={
            'I': 1,
            'V': 5,
            'X': 10,
            'L': 50,
            'C': 100,
            'D': 500,
            'M': 1000
        }
        return val.get(ch,0)