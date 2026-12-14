class Solution(object):
    def findContentChildren(self, g, s):
        """
        :type g: List[int]
        :type s: List[int]
        :rtype: int
        """
        g.sort()
        s.sort()
        child =0
        for cookie in s:
            if child<len(g) and cookie >=g[child]:
                child +=1
        return child