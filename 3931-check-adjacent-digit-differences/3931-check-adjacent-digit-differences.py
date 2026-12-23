class Solution:
    def isAdjacentDiffAtMostTwo(self, s: str) -> bool:
        '''
            Time complexity = O(n), 
            Space complexity = O(1)
        '''

        n = len(s)

        for i in range(n - 1) :
            s_ch, next_ch = s[i], s[i + 1]
            s_num, next_num = int(s_ch), int(next_ch)

            if(abs(s_num - next_num) > 2) :
                return False
        
        return True