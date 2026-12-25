class Solution:
    def makeEqual(self, words: list[str]) -> bool:
        '''
            Using freq_dict :- 
                Time complexity = O(n * m), 
                Space complexity = O(26) = O(1) 
        '''

        n = len(words)
        freq_dict = dict()

        for i in range(n) :
            word_i = words[i]
            m = len(word_i)

            for j in range(m) :
                word_i_ch = word_i[j]
                freq_dict[word_i_ch] = freq_dict.get(word_i_ch, 0) + 1
        
        for freq_count in freq_dict.values() :
            if(freq_count % n != 0) :
                return False
        
        return True