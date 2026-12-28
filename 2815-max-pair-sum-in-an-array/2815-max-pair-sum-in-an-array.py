class Solution:
    def getLargestDigitNum(self, num : int) -> int :
        largest_digit = 0

        while(num > 0) :
            rem = (num % 10)
            largest_digit = max(largest_digit, rem)

            if(largest_digit == 9) :
                return 9
            
            num //= 10
        
        return largest_digit

    def maxSum(self, nums: List[int]) -> int:
        '''
            Optimal approach :-
            
                Time complexity = O(n), 
                Space complexity = O(1)
        '''

        n = len(nums)
        max_sum = -1
        max_digit= -1
        max_by_digit = [0] * 10

        for i in range(n) :
            num_i = nums[i]
            max_digit = self.getLargestDigitNum(num_i)

            if(max_by_digit[max_digit] > 0) :
                max_sum= max(max_sum, max_by_digit[max_digit] + num_i)
            
            max_by_digit[max_digit] = max(num_i, max_by_digit[max_digit])
        
        return max_sum