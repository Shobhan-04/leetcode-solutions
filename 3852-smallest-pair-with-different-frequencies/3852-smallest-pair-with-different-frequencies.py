class Solution:
    def minDistinctFreqPair(self, nums: list[int]) -> list[int]:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the freq_dict.
        '''

        n = len(nums)

        freq_dict = Counter(nums)        
        x = min(freq_dict)
        freq_x = freq_dict[x]

        y = float('inf')

        for num, count in freq_dict.items() :
           if(count != freq_x and num < y) :
            y = num
        
        return([-1, -1] if y == float('inf') else [x, y])