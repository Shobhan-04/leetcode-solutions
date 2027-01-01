class Solution:
    def isSorted(self, nums: List[int], n : int) -> int :
        for i in range(n - 1) :
            num, next_num = nums[i], nums[i + 1]

            if(num > next_num) :
                return False
        
        return True

    def minimumPairRemoval(self, nums: List[int]) -> int:
        '''
            Time complexity = O(n^2), 
            Space complexity = O(1)
        '''

        n = len(nums)
        min_num_of_ops = 0

        while(self.isSorted(nums, n) == False) :
            min_sum, min_idx = float('inf'), -1

            for i in range(n - 1) :
                curr_sum = (nums[i] + nums[i + 1])

                if(curr_sum < min_sum) :
                    min_sum = curr_sum
                    min_idx = i
            
            nums[min_idx] = min_sum

            for i in range((min_idx + 1), n - 1) :
                nums[i] = nums[i + 1]
            
            n -= 1
            min_num_of_ops += 1
        
        return min_num_of_ops