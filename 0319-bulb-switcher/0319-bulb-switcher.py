class Solution:
    def bulbSwitch(self, n: int) -> int:
        '''
            Time complexity = O(1), 
            Space complexity = O(1)
        '''

        if(n == 0) :
            return 0
        
        if(n == 1) :
            return 1
        
        return(int(sqrt(n)))