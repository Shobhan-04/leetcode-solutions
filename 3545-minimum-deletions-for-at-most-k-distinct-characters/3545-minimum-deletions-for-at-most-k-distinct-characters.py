class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(26) = O(1)
        '''

        n = len(s)
        freq_lst = [0] * 26

        for i in range(n) :
            s_ch = s[i]
            freq_lst[ord(s_ch) - ord('a')] += 1
        
        min_deletions = 0

        freq_lst.sort()

        for j in range(26 - k) :
            min_deletions += freq_lst[j]
        
        return min_deletions