class Solution:
    def maxProduct(self, nums: list[int]) -> int:
        '''
            Optimal Two-pointer approach :-
                Time complexity = O(n), 
                Space complexity = O(1)
        '''

        n = len(nums)
        max_product_of_subarray = float('-inf')

        i = 0

        prefix, suffix = 1, 1

        while(i < n) :
            num = nums[i]

            if(prefix == 0) :
                prefix = 1
            elif(suffix == 0) :
                suffix = 1
            
            prefix *= num
            suffix *= nums[n - i - 1]

            curr_max_product_of_subarray = max(prefix, suffix)
            max_product_of_subarray = max(max_product_of_subarray, curr_max_product_of_subarray)

            i += 1

        return max_product_of_subarray