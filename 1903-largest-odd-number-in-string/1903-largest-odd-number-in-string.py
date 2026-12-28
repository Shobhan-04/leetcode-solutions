class Solution:
    def largestOddNumber(self, num: str) -> str:
        ''' 
            Time complexity = O(n), 
            Space complexity = O(1)
        '''

        n = len(num)

        # Base case : If the last character is an odd character so, return num directly.
        if(int(num[n - 1]) % 2 != 0) :
            return num
        
        for i in range(n - 1, -1, -1) : # Iterate backwards.
            num_ch = num[i] # Get each character.
            num_int = int(num_ch) # Convert num_ch to corresponding integer.

            if(num_int % 2 != 0) : # If num_int is an odd number.
                return num[ : (i + 1)] # Extract the substring from 0 to (i + 1).
        
        return "" # Return "", if num contains all even characters.