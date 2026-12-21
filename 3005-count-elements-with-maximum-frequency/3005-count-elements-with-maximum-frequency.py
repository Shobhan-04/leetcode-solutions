class Solution:
    def maxFrequencyElements(self, nums: List[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(101) = O(1)
        '''

        n = len(nums)

        temp_list = [0] * 101

        max_freq, count_elems = float('-inf'), 0

        for i in range(n) :
            num = nums[i]
            temp_list[num] += 1
            max_freq = max(max_freq, temp_list[num]) 

        for i in range(101) :
            if(temp_list[i] == max_freq) :
                count_elems += max_freq
        
        return count_elems