class Solution(object):
    def assignUmbrella(self, rain):
        """
        :type rain: List[int]
        :rtype: List[str]
        """
        n=len(rain)
        res=[""]*n
        alice_count=0
        bob_count =0
        for i in range(n):
            alice_needs=(i<n-1) and (rain[i]==1 and rain[i+1] ==1)
            bob_needs=(rain[i] ==1)
            if alice_needs and bob_needs:
                if alice_count <=bob_count:
                    res[i] = "Alice"
                    alice_count +=1
                else:
                    res[i] = "Bob"
                    bob_count +=1
            elif alice_needs:
                res[i] = "Alice"
                alice_count +=1
            elif bob_needs:
                res[i] = "Bob"
                bob_count += 1
            else:
                res[i] = "None"
        return res