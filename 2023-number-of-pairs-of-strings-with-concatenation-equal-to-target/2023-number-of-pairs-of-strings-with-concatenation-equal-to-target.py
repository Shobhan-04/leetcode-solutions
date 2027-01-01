class Solution:
    def numOfPairs(self, nums: list[str], target: str) -> int:
        '''
            Time complexity = O(n^2 * m),
            Space complexity = O(m) -> Auxiliary space for the num_str_i + num_str_j. 
        '''

        n = len(nums)
        num_of_pairs_of_indices = 0

        for i in range(n) :
            num_str_i = nums[i]

            for j in range((i + 1), n) :
                num_str_j = nums[j]

                if((num_str_i + num_str_j) == target) :
                    num_of_pairs_of_indices += 1
                
                if((num_str_j + num_str_i) == target) :
                    num_of_pairs_of_indices += 1
        
        return num_of_pairs_of_indices