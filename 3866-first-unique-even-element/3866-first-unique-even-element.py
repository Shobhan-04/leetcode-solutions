class Solution:
    def firstUniqueEven(self, nums: list[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(1)
        '''

        n = len(nums)
        unique_even_list = [0] * (101)

        for i in range(n) :
            num = nums[i]

            if(num % 2 == 0) :
                unique_even_list[num] += 1
        
        for i in range(n) :
            num = nums[i]

            if(num % 2 == 0 and unique_even_list[num] == 1) :
                return num
        
        return -1