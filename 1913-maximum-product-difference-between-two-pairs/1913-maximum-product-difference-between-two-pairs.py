class Solution:
    def maxProductDifference(self, nums: List[int]) -> int:
        '''
            Optimal Approach :-
            
                Time complexity = O(n), 
                Space complexity = O(1) 
        '''

        n = len(nums)
        largest, second_largest = float('-inf'), float('-inf')
        smallest, second_smallest = float('inf'), float('inf')
        max_product_difference = float('-inf')

        for i in range(n) : 
            num = nums[i]

            if(num > largest) :
                second_largest = largest
                largest = num
            elif(num > second_largest) :
                second_largest = num
            
            if(num < smallest) :
                second_smallest = smallest
                smallest = num
            elif(num < second_smallest) :
                second_smallest = num
            
        max_product_difference = (largest * second_largest) - (smallest * second_smallest)

        return max_product_difference