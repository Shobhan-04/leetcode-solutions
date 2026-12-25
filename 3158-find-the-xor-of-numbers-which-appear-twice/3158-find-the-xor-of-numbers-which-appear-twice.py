class Solution:
    def duplicateNumbersXOR(self, nums: List[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the freq_set.
        '''

        n = len(nums)
        freq_set = set()
        xor_of_nums = 0

        for i in range(n) :
            num = nums[i]

            if(num in freq_set) :
                xor_of_nums ^= num
            else :
                freq_set.add(num)

        return xor_of_nums        