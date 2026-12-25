class Solution:
    def countQuadruplets(self, nums: list[int]) -> int:
        '''
            Time complexity = O(n^3), 
            Space complexity = O(101) = O(1)
        '''

        n = len(nums)
        freq_lst = [0] * 101
        quadruplets_count = 0

        for c in range(n - 2, 1, -1) :
            freq_lst[nums[c + 1]] += 1

            for b in range(c - 1, 0, -1) :
                m = len(freq_lst)
            
                for a in range(b) :
                    sum = (nums[a] + nums[b] + nums[c])

                    if(sum >= 0 and sum < m) :
                        quadruplets_count += freq_lst[sum]
            
        return quadruplets_count