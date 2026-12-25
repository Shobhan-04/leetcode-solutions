class Solution:
    def countQuadruplets(self, nums: list[int]) -> int:
        '''
            Time complexity = O(n^2), 
            Space complexity = O(n^2) -> Auxiliary space for the freq_dict.
        '''

        n = len(nums)
        freq_dict = dict()
        quadruplets_count = 0

        for b in range(n - 3, 0, -1) :
            c = (b + 1)

            for d in range(c + 1, n) :
                diff = (nums[d] - nums[c])
                freq_dict[diff] = freq_dict.get(diff, 0) + 1
        
            for a in range(b) :
                sum = (nums[a] + nums[b])
                quadruplets_count += freq_dict.get(sum, 0)
            
        return quadruplets_count