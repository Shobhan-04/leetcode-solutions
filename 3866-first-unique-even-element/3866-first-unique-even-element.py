class Solution:
    def firstUniqueEven(self, nums: list[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the unique_even_dict.
        '''

        n = len(nums)
        unique_even_dict = dict()

        for i in range(n) :
            num = nums[i]

            if(num % 2 == 0) :
                unique_even_dict[num] = unique_even_dict.get(num, 0) + 1
        
        for i in range(n) :
            num = nums[i]

            if(num % 2 == 0 and unique_even_dict.get(num) == 1) :
                return num
        
        return -1