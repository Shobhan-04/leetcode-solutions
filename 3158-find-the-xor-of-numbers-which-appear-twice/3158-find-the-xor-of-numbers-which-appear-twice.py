class Solution:
    def duplicateNumbersXOR(self, nums: List[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the freq_dict.
        '''

        n = len(nums)
        freq_dict = Counter(nums)
        xor_of_nums = 0

        for num, count_freq in freq_dict.items() :
            if(count_freq == 2) :
                xor_of_nums ^= num

        return xor_of_nums        