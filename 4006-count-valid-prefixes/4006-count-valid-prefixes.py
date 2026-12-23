class Solution:
    def countValidPrefixes(self, s: str) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(1)
        '''

        n = len(s)

        valid_prefixes_count = 0
        ones_count, zeros_count = 0, 0

        for i in range(n) :
            s_ch = s[i]

            if(s_ch == '0') :
                zeros_count += 1
            elif(s_ch == '1') :
                ones_count += 1
        
            # A string is considered alternating if no two adjacent characters are equal :
            if(abs(ones_count - zeros_count) <= 1) :
                valid_prefixes_count += 1

        return valid_prefixes_count # Return the number of valid prefixes of s.