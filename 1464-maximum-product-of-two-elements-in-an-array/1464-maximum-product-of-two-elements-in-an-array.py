class Solution:
    def maxProduct(self, nums: list[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(1)
        '''

        n = len(nums)
        largest, second_largest = float('-inf'), float('-inf')
        max_product = 1

        for i in range(n) :
            num = nums[i]

            if(num > largest) :
                second_largest = largest
                largest = num
            elif(num > second_largest) :
                second_largest = num
            
        max_product = (largest - 1) * (second_largest - 1)

        return max_product