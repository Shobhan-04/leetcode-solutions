class Solution:
    def isPrefixString(self, s: str, words: list[str]) -> bool:
        '''
            Time complexity = O(m + n), 
            Space complexity = O(1)
        '''

        m, n = len(s), len(words)
        
        i = 0

        for word in words :
            for word_ch in word :
                if(i < m and word_ch == s[i]) :
                    i += 1
                else :
                    return False
            
            if(i == m) :
                return True

        return False