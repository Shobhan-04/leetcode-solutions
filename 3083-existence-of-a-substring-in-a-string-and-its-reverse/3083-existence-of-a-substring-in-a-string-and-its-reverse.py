class Solution:
    def reverse(self, s : str) -> str :
        n = len(s)
        left, right = 0, (n - 1)
        chars = list(s)

        while(left < right) :
            chars[left], chars[right] = chars[right], chars[left]
            left += 1
            right -= 1
        
        return "".join(chars)

    def isSubstringPresent(self, s: str) -> bool:
        '''
            Time complexity = O(n^2), 
            Space complexity = O(n) -> Auxiliary space for the storing the rev_str.
        '''

        n = len(s)

        rev_str = self.reverse(s)

        for i in range(n - 1) :
            sub_str = s[i : i + 2]
            if(sub_str in rev_str) :
                return True
        
        return False