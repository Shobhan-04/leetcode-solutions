class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the ops_set.
        '''
        
        n = len(nums)

        i = (n - 1)
        min_no_of_ops = 0
        ops_set = set()

        while(i >= 0) :
            num = nums[i]
            
            if(len(ops_set) == k) :
                break 

            elif(num <= k) :
                ops_set.add(num)
            
            min_no_of_ops += 1

            i -= 1
        
        return min_no_of_ops