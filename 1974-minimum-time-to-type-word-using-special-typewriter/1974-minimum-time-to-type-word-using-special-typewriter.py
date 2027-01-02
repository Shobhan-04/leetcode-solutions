class Solution:
    def minTimeToType(self, word: str) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(1)
        '''

        n = len(word)
        min_num_of_seconds = 0
        curr = 'a'

        for i in range(n) : # O(n)
            word_ch = word[i]

            seconds_diff = int(abs(ord(word_ch) - ord(curr)))
            MOD_seconds_diff = (26 - seconds_diff)
            minimum_moves = min(seconds_diff, MOD_seconds_diff)

            min_num_of_seconds += (minimum_moves + 1)
            curr = word_ch
        
        return min_num_of_seconds