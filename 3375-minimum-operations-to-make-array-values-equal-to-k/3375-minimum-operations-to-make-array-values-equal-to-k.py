class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        '''
            Brute Force approach :-
                Time complexity = O(n), 
                Space complexity = O(1) 
        '''

        n = len(nums)
        
        i = 0
        min_num_of_ops = 0

        seen_arr = [False] * 101

        while(i < n) :
            num = nums[i]

            if(num < k) :
                return -1
            elif(num > k and not seen_arr[num]) :
                seen_arr[num] = True
                min_num_of_ops += 1

            i += 1
        
        return min_num_of_ops