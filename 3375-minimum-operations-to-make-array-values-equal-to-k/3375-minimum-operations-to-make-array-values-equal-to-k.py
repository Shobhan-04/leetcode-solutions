class Solution:
    def minOperations(self, nums: List[int], k: int) -> int:
        '''
            Brute Force approach :-
                Time complexity = O(n), 
                Space complexity = O(n) -> Auxiliary space for the seen_set.
        '''

        n = len(nums)
        
        i = 0
        min_num_of_ops = float('inf')

        seen_set = set()

        while(i < n) :
            num = nums[i]

            if(num < k) :
                return -1
            elif(num > k) :
                seen_set.add(num)

            i += 1
        
        min_num_of_ops = len(seen_set)
        
        return min_num_of_ops