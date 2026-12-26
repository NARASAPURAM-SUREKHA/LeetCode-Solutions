class Solution(object):
    def spiralOrder(self, matrix):
        """
        :type matrix: List[List[int]]
        :rtype: List[int]
        """
        res =[]
        rb,re=0,len(matrix)- 1
        cb,ce=0,len(matrix[0])-1
        while rb <=re and cb<=ce:
            # Right
            for i in range(cb,ce+1):
                res.append(matrix[rb][i])
            rb +=1
            # Down
            for i in range(rb,re+1):
                res.append(matrix[i][ce])
            ce -=1
            # Left
            if rb <= re:
                for i in range(ce,cb -1,-1):
                    res.append(matrix[re][i])
                re -=1
            # Up
            if cb <=ce:
                for i in range(re,rb-1,-1):
                    res.append(matrix[i][cb])
                cb +=1
        return res