class Solution:
    def getLargestDigitNum(self, num : int) -> int :
        max_digit = 0

        while(num > 0) :
            rem = (num % 10)
            max_digit = max(max_digit, rem)

            if(max_digit == 9) :
                return 9
            
            num //= 10
        
        return max_digit

    def maxSum(self, nums: List[int]) -> int:
        '''
            Better approach :-
            
                Time complexity = O(n^2), 
                Space complexity = O(1)
        '''

        n = len(nums)
        max_sum = -1
        max_digit_num_i, max_digit_num_j = -1, -1

        for i in range(n) :
            num_i = nums[i]
            max_digit_num_i = self.getLargestDigitNum(num_i)

            for j in range((i + 1), n) :
                num_j = nums[j]
                max_digit_num_j = self.getLargestDigitNum(num_j)

                if(max_digit_num_i == max_digit_num_j) :
                    max_sum = max(max_sum, (num_i + num_j))
        
        return max_sum