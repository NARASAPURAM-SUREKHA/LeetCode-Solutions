class Solution(object):
    def findGCD(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        min_num=nums[0]
        max_num=nums[0]
        for num in nums:
            min_num = min(min_num,num)
            max_num =max(max_num,num)
        return self.gcd(min_num, max_num)
    def gcd(self,a,b):
        if b ==0:
            return a
        return self.gcd(b,a%b)