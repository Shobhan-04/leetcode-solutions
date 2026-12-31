class Solution:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        '''
            Brute force approach :-
            
                Time complexity = O(n), 
                Space complexity = O(n)
        '''

        n = len(nums)

        freq_dict = Counter(nums)
        result = [0] * 2
        idx = 0

        for elem, freq_elem in freq_dict.items() :
            
            if(freq_elem == 2) :
                result[idx] = elem
                idx += 1
            
        return result