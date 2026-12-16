class Solution(object):
    def minOperations(self, s):
        """
        :type s: str
        :rtype: int
        """
        n = len(s)

        sorted_str = True

        for i in range(1, n):
            if s[i - 1] > s[i]:
                sorted_str = False
                break

        if sorted_str:
            return 0

        if n == 2:
            return -1
        min_alp = 'z'
        max_alp = 'a'
        for ch in s:
            min_alp = min(min_alp, ch)
            max_alp=max(max_alp,ch)

        if s[0] == min_alp or s[n - 1] == max_alp:
            return 1
        for i in range(1, n-1):
            if s[i] ==min_alp or s[i] == max_alp:
                return 2
        return 3